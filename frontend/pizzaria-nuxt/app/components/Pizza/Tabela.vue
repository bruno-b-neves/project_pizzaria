<template>
	<div v-if="pending" class="p-8 text-center text-slate-400">
		Carregando pizzas... <!-- Exibe uma mensagem de carregamento enquanto os dados estão sendo buscados -->
	</div>

	<div v-else-if="error" class="p-8 text-center text-red-500">
		Erro ao carregar pizzas.
	</div>

	<table v-else-if="pizzas && pizzas.length > 0" class="w-full text-left border-collapse">
		<thead class="bg-gray-100 border-b">
			<tr>
				<th class="px-4 py-2 border-b">ID</th>
				<th class="px-4 py-2 border-b">Nome</th>
				<th class="px-4 py-2 border-b">Descrição</th>
				<th class="px-4 py-2 border-b">Preço</th>
				<th class="px-4 py-2 border-b">Registro</th>
				<th class="px-4 py-2 border-b">Ações</th>
			</tr>
		</thead>
		<tbody>
			<tr v-for="pizza in pizzas" :key="pizza.id_pizza" class="hover:bg-gray-50 border-b last:border-none transition">
				<td class="px-4 py-2 border-b">{{ pizza.id_pizza }}</td>
				<td class="px-4 py-2 border-b">{{ pizza.nome }}</td>
				<td class="px-4 py-2 border-b">{{ pizza.descricao }}</td>
				<td class="px-4 py-2 border-b">{{ pizza.preco }}</td>
				<td class="px-4 py-2 border-b">{{ pizza.data_registro }}</td>
				<td class="px-4 py-2 border-b">
					<button class="text-yellow-500 hover:text-yellow-700 mx-2" :aria-label="`Editar preço de ${pizza.nome}`" :disabled="busyId !== null" @click="startPriceEdit(pizza, $event)">
						<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
							<path fill="currentColor" d="M4 21q-.425 0-.712-.288T3 20v-2.425q0-.4.15-.763t.425-.637L16.2 3.575q.3-.275.663-.425t.762-.15t.775.15t.65.45L20.425 5q.3.275.437.65T21 6.4q0 .4-.138.763t-.437.662l-12.6 12.6q-.275.275-.638.425t-.762.15zM17.6 7.8L19 6.4L17.6 5l-1.4 1.4z"/></svg>
					</button>
					<button class="text-red-500 hover:text-red-700" :aria-label="`Excluir ${pizza.nome}`" :disabled="busyId !== null" @click="deletePizza(pizza.id_pizza)">
						<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
							<path fill="currentColor" d="M7 21q-.825 0-1.412-.587T5 19V6H4V4h5V3h6v1h5v2h-1v13q0 .825-.587 1.413T17 21zm2-4h2V8H9zm4 0h2V8h-2z"/></svg>
					</button>
				</td>
			</tr>
		</tbody>
	</table>

	<div v-else class="flex flex-col flex-1 items-center justify-center p-12">
		<PizzaRegistro />
	</div>

  <p v-if="mutationError" role="alert" class="mt-4 text-red-600">{{ mutationError }}</p>
  <form v-if="editingPizza" class="w-full md:w-6/12 mt-6 p-4 border rounded" :aria-busy="busyId !== null" @submit.prevent="updatePrice()">
    <h3 class="font-bold mb-3">Editar preço de {{ editingPizza.nome }}</h3>
    <label for="pizza-edit-price">Preço</label>
    <input id="pizza-edit-price" ref="priceInput" v-model.number="editedPrice" type="number" min="0.01" step="0.01" required :disabled="busyId !== null" class="w-full p-2 border rounded">
    <div class="flex gap-3 mt-3">
      <button type="submit" :disabled="busyId !== null" class="bg-blue-500 text-white px-4 py-2 rounded">{{ busyId !== null ? 'Salvando...' : 'Salvar preço' }}</button>
      <button type="button" :disabled="busyId !== null" class="px-4 py-2" @click="closePriceEdit()">Cancelar</button>
    </div>
  </form>
</template>

<script setup>
const config = useRuntimeConfig();
const { data: pizzas, pending, error, refresh } = await useFetch(`${config.public.apiBase}/pizzas`);
const busyId = ref(null);
const mutationError = ref('');
const editingPizza = ref(null);
const editedPrice = ref('');
const priceInput = ref(null);
let editingTrigger = null;

const startPriceEdit = async (pizza, event) => {
  if (busyId.value !== null) return;
  editingTrigger = event?.currentTarget ?? null;
  editingPizza.value = { ...pizza };
  editedPrice.value = pizza.preco;
  mutationError.value = '';
  await nextTick();
  priceInput.value?.focus();
};

const closePriceEdit = async () => {
  if (busyId.value !== null) return;
  editingPizza.value = null;
  editedPrice.value = '';
  await nextTick();
  editingTrigger?.focus();
};

const runMutation = async (id, request) => {
  if (busyId.value !== null) return false;
  busyId.value = id;
  mutationError.value = '';
  try {
    await request();
    try {
      await refresh();
    } catch {
      mutationError.value = 'A alteração foi salva, mas a lista não pôde ser atualizada. Recarregue a página.';
    }
    return true;
  } catch {
    mutationError.value = 'Não foi possível salvar a alteração. Confira sua conexão e tente novamente.';
    return false;
  } finally {
    busyId.value = null;
  }
};

const updatePrice = async () => {
  if (!editingPizza.value || busyId.value !== null) return;
  const preco = Number(editedPrice.value);
  if (editedPrice.value === '' || !Number.isFinite(preco) || preco <= 0) {
    mutationError.value = 'Informe um preço maior que zero.';
    return;
  }
  const pizza = editingPizza.value;
  const saved = await runMutation(pizza.id_pizza, () => $fetch(`${config.public.apiBase}/pizzas/${pizza.id_pizza}`, {
    method: 'PUT',
    body: { ...pizza, preco }
  }));
  if (saved) await closePriceEdit();
};

const deletePizza = async (id) => {
  if (busyId.value !== null || !confirm('Tem certeza que deseja deletar esta pizza?')) return;
  await runMutation(id, () => $fetch(`${config.public.apiBase}/pizzas/${id}`, { method: 'DELETE' }));
};
</script>

<style>

</style>
