import test from 'node:test';
import assert from 'node:assert/strict';
import { readFile } from 'node:fs/promises';
import vm from 'node:vm';

// Exercita os scripts reais com as fronteiras Nuxt/HTTP simuladas.
// Não monta os templates nem substitui testes no navegador.
async function loadComponent(file, names, options = {}) {
  const source = await readFile(new URL('../app/components/Pizza/' + file, import.meta.url), 'utf8');
  const script = source.match(/<script setup>([\s\S]*?)<\/script>/)?.[1];
  assert.ok(script, 'Script setup ausente em ' + file);
  const calls = [];
  let refreshes = 0;
  const refresh = async () => { refreshes++; await options.refresh?.(); };
  const context = {
    ref: value => ({ value }),
    useRuntimeConfig: () => ({ public: { apiBase: 'https://api.example.test' } }),
    useFetch: async () => ({ data: { value: [] }, pending: { value: false }, error: { value: null }, refresh }),
    nextTick: async () => {},
    refreshNuxtData: refresh,
    confirm: () => options.confirm ?? true,
    $fetch: async (url, request) => { calls.push({ url, ...request }); return options.request?.(url, request); }
  };
  const api = await vm.runInNewContext('(async () => {' + script + '\nreturn {' + names.join(',') + '}; })()', context);
  return { api, calls, get refreshes() { return refreshes; } };
}
const register = options => loadComponent('Registro.vue', ['criarPizza', 'cancelarCadastro', 'pizzaForm', 'exibirForm', 'submitting', 'submitError'], options);
const table = options => loadComponent('Tabela.vue', ['startPriceEdit', 'updatePrice', 'deletePizza', 'editingPizza', 'editedPrice', 'busyId', 'mutationError', 'priceInput'], options);
const pizza = { id_pizza: 7, nome: 'Margherita', descricao: 'Tomate', preco: 40 };

test('cadastro rejeita nome vazio e preços inválidos sem chamar a API', async () => {
  for (const [nome, preco] of [[' ', 10], ['Pizza', ''], ['Pizza', 0], ['Pizza', -1], ['Pizza', 'abc'], ['Pizza', Infinity]]) {
    const h = await register();
    h.api.pizzaForm.value = { nome, descricao: '', preco };
    await h.api.criarPizza();
    assert.equal(h.calls.length, 0);
    assert.match(h.api.submitError.value, /nome e um preço/);
  }
});
test('cadastro envia nome limpo e preço numérico, e limpa apenas após sucesso', async () => {
  const h = await register();
  h.api.exibirForm.value = true;
  h.api.pizzaForm.value = { nome: ' Pizza ', descricao: 'Queijo', preco: '29.90' };
  await h.api.criarPizza();
  assert.equal(h.calls[0].body.nome, 'Pizza');
  assert.equal(h.calls[0].body.preco, 29.9);
  assert.equal(h.calls[0].method, 'POST');
  assert.equal(h.api.pizzaForm.value.nome, '');
  assert.equal(h.api.exibirForm.value, false);
  assert.equal(h.refreshes, 1);
});
test('cadastro bloqueia envio duplicado e cancelamento durante a requisição', async () => {
  let finish;
  const waiting = new Promise(resolve => { finish = resolve; });
  const h = await register({ request: () => waiting });
  h.api.pizzaForm.value = { nome: 'Pizza', descricao: '', preco: 20 };
  const first = h.api.criarPizza();
  await h.api.criarPizza();
  h.api.cancelarCadastro();
  assert.equal(h.calls.length, 1);
  assert.equal(h.api.pizzaForm.value.nome, 'Pizza');
  assert.equal(h.api.submitting.value, true);
  finish();
  await first;
  assert.equal(h.api.submitting.value, false);
});
test('falha no cadastro preserva dados e libera tentativa posterior', async () => {
  const h = await register({ request: () => { throw Error('offline'); } });
  h.api.exibirForm.value = true;
  h.api.pizzaForm.value = { nome: 'Pizza', descricao: 'Queijo', preco: 20 };
  await h.api.criarPizza();
  assert.equal(h.api.pizzaForm.value.nome, 'Pizza');
  assert.equal(h.api.exibirForm.value, true);
  assert.equal(h.api.submitting.value, false);
  assert.equal(h.refreshes, 0);
  assert.match(h.api.submitError.value, /Não foi possível salvar/);
});
test('falha de atualização da lista informa que o cadastro foi salvo', async () => {
  const h = await register({ refresh: () => { throw Error('refresh'); } });
  h.api.pizzaForm.value = { nome: 'Pizza', descricao: '', preco: 20 };
  await h.api.criarPizza();
  assert.equal(h.calls.length, 1);
  assert.match(h.api.submitError.value, /foi salva/);
  assert.equal(h.api.pizzaForm.value.nome, '');
});
test('edição envia o novo preço e mantém o objeto original intacto', async () => {
  const h = await table();
  let focused = 0;
  h.api.priceInput.value = { focus: () => focused++ };
  await h.api.startPriceEdit(pizza);
  h.api.editedPrice.value = '45.50';
  await h.api.updatePrice();
  assert.equal(h.calls[0].method, 'PUT');
  assert.equal(h.calls[0].url, 'https://api.example.test/pizzas/7');
  assert.equal(h.calls[0].body.preco, 45.5);
  assert.equal(pizza.preco, 40);
  assert.equal(h.api.editingPizza.value, null);
  assert.equal(focused, 1);
});
test('edição rejeita preço inválido sem enviar alteração', async () => {
  const h = await table();
  await h.api.startPriceEdit(pizza);
  h.api.editedPrice.value = -2;
  await h.api.updatePrice();
  assert.equal(h.calls.length, 0);
  assert.notEqual(h.api.editingPizza.value, null);
  assert.match(h.api.mutationError.value, /maior que zero/);
});
test('falha no PUT conserva a edição e libera o bloqueio', async () => {
  const h = await table({ request: () => { throw Error('offline'); } });
  await h.api.startPriceEdit(pizza);
  h.api.editedPrice.value = 45;
  await h.api.updatePrice();
  assert.equal(h.api.editingPizza.value.id_pizza, 7);
  assert.equal(h.api.editedPrice.value, 45);
  assert.equal(h.api.busyId.value, null);
  assert.equal(h.refreshes, 0);
  assert.match(h.api.mutationError.value, /Não foi possível salvar/);
});
test('exclusão cancelada não envia requisição', async () => {
  const h = await table({ confirm: false });
  await h.api.deletePizza(7);
  assert.equal(h.calls.length, 0);
});
test('operações concorrentes ficam bloqueadas até o término da gravação', async () => {
  let finish;
  const waiting = new Promise(resolve => { finish = resolve; });
  const h = await table({ request: () => waiting });
  const first = h.api.deletePizza(7);
  await h.api.deletePizza(7);
  await h.api.startPriceEdit(pizza);
  assert.equal(h.calls.length, 1);
  assert.equal(h.api.busyId.value, 7);
  assert.equal(h.api.editingPizza.value, null);
  finish();
  await first;
  assert.equal(h.api.busyId.value, null);
});
test('PUT bem-sucedido com falha na leitura não repete a gravação', async () => {
  const h = await table({ refresh: () => { throw Error('refresh'); } });
  await h.api.startPriceEdit(pizza);
  h.api.editedPrice.value = 45;
  await h.api.updatePrice();
  assert.equal(h.calls.length, 1);
  assert.equal(h.api.editingPizza.value, null);
  assert.match(h.api.mutationError.value, /foi salva/);
});
