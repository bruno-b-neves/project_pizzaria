<template>
	<div class="mb-4 text-yellow-500">
		<svg xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="0 0 24 24">
			<path fill="currentColor" d="M2.725 21q-.275 0-.5-.137t-.35-.363t-.137-.488t.137-.512l9.25-16q.15-.25.388-.375T12 3t.488.125t.387.375l9.25 16q.15.25.138.513t-.138.487t-.35.363t-.5.137zM12 18q.425 0 .713-.288T13 17t-.288-.712T12 16t-.712.288T11 17t.288.713T12 18m0-3q.425 0 .713-.288T13 14v-3q0-.425-.288-.712T12 10t-.712.288T11 11v3q0 .425.288.713T12 15"/>
		</svg>
	</div>
	<h3 class="text-lg font-medium text-gray-900">Nenhuma pizza cadastrada!</h3>
	<p class="text-gray-500 mb-6">Parece que o cardápio está vazio no momento.</p>
	<button :disabled="submitting" class="bg-blue-500 hover:bg-blue-700 text-white uppercase text-xs font-bold py-2 px-4 rounded" @click="exibirForm = !exibirForm">
		Registrar Pizza
	</button>

	<p v-if="submitError" role="alert" class="mt-4 text-red-600">{{ submitError }}</p>

	<div v-if="exibirForm" class="w-full md:w-6/12 mt-8 p-4 border border-gray-200 rounded bg-white shadow-inner">
		<h4 class="font-bold mb-4">Novo Cadastro</h4>
		<form @submit.prevent="criarPizza()" :aria-busy="submitting">
			<div class="mb-3">
				<label for="pizzaNome">Nome: <span class="text-red-500">*</span></label>
				<input :disabled="submitting" type="text" id="pizzaNome" v-model="pizzaForm.nome" required class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="mb-3">
				<label for="pizzaDescricao">Descrição:</label>
				<input :disabled="submitting" type="text" id="pizzaDescricao" v-model="pizzaForm.descricao" class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="mb-3">
				<label for="pizzaPreco">Preço: <span class="text-red-500">*</span></label>
				<input :disabled="submitting" type="number" id="pizzaPreco" v-model.number="pizzaForm.preco" min="0.01" step="0.01" required class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="flex justify-end gap-2">
				<button :disabled="submitting" type="submit" class="bg-blue-500 hover:bg-blue-700 text-white uppercase text-xs font-bold py-2 px-4 rounded order-2">
					{{ submitting ? 'Salvando...' : 'Salvar' }}
				</button>
				<button :disabled="submitting" type="button" class="text-red-500 hover:text-red-700 font-bold uppercase text-xs py-2 px-4 order-1" @click="cancelarCadastro()">
					Cancelar
				</button>
			</div>
		</form>
	</div>
</template>

<script setup>
const config = useRuntimeConfig();
const exibirForm = ref(false);
const pizzaForm = ref({ nome: '', descricao: '', preco: '' });
const submitting = ref(false);
const submitError = ref('');

const criarPizza = async () => {
  if (submitting.value) return;
  submitError.value = '';
  const nome = pizzaForm.value.nome.trim();
  const preco = Number(pizzaForm.value.preco);
  if (!nome || pizzaForm.value.preco === '' || !Number.isFinite(preco) || preco <= 0) {
    submitError.value = 'Informe um nome e um preço maior que zero.';
    return;
  }
  submitting.value = true;
  try {
    await $fetch(`${config.public.apiBase}/pizzas`, {
      method: 'POST',
      body: { ...pizzaForm.value, nome, preco }
    });
  } catch {
    submitError.value = 'Não foi possível salvar a pizza. Confira sua conexão e tente novamente.';
    return;
  } finally {
    submitting.value = false;
  }
  pizzaForm.value = { nome: '', descricao: '', preco: '' };
  exibirForm.value = false;
  try {
    await refreshNuxtData();
  } catch {
    submitError.value = 'A pizza foi salva, mas a lista não pôde ser atualizada. Recarregue a página.';
  }
};

const cancelarCadastro = () => {
  if (submitting.value) return;
  exibirForm.value = false;
  submitError.value = '';
  pizzaForm.value = { nome: '', descricao: '', preco: '' };
};
</script>

<style>

</style>
