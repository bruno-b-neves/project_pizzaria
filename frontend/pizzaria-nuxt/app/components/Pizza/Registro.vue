<template>
	<div class="mb-4 text-yellow-500">
		<svg xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="0 0 24 24">
			<path fill="currentColor" d="M2.725 21q-.275 0-.5-.137t-.35-.363t-.137-.488t.137-.512l9.25-16q.15-.25.388-.375T12 3t.488.125t.387.375l9.25 16q.15.25.138.513t-.138.487t-.35.363t-.5.137zM12 18q.425 0 .713-.288T13 17t-.288-.712T12 16t-.712.288T11 17t.288.713T12 18m0-3q.425 0 .713-.288T13 14v-3q0-.425-.288-.712T12 10t-.712.288T11 11v3q0 .425.288.713T12 15"/>
		</svg>
	</div>
	<h3 class="text-lg font-medium text-gray-900">Nenhuma pizza cadastrada!</h3>
	<p class="text-gray-500 mb-6">Parece que o cardápio está vazio no momento.</p>
	<button class="bg-blue-500 hover:bg-blue-700 text-white uppercase text-xs font-bold py-2 px-4 rounded" @click="exibirForm = !exibirForm">
		Registrar Pizza
	</button>

	<div v-if="exibirForm" class="w-6/12 mt-8 p-4 border border-gray-200 rounded bg-white shadow-inner">
		<h4 class="font-bold mb-4">Novo Cadastro</h4>
		<form @submit.prevent="criarPizza()">
			<div class="mb-3">
				<label for="pizzaNome">Nome: <span class="text-red-500">*</span></label>
				<input type="text" id="pizzaNome" v-model="pizzaForm.nome" required class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="mb-3">
				<label for="pizzaDescricao">Descrição:</label>
				<input type="text" id="pizzaDescricao" v-model="pizzaForm.descricao" class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="mb-3">
				<label for="pizzaPreco">Preço: <span class="text-red-500">*</span></label>
				<input type="number" id="pizzaPreco" v-model="pizzaForm.preco" required class="w-full p-1 mb-1 border border-gray-200 rounded">
			</div>
			<div class="flex justify-end gap-2">
				<button type="submit" class="bg-blue-500 hover:bg-blue-700 text-white uppercase text-xs font-bold py-2 px-4 rounded order-2">
					Salvar
				</button>
				<button type="button" class="text-red-500 hover:text-red-700 font-bold uppercase text-xs py-2 px-4 order-1" @click="cancelarCadastro()">
					Cancelar
				</button>
			</div>
		</form>
	</div>
</template>

<script setup>
const config = useRuntimeConfig();

// Controla a exibição do formulário de registro
const exibirForm = ref(false);

// Formulário para registrar nova pizza
const pizzaForm = ref({nome: '', descricao: '', preco: ''});

// Registrar nova pizza
const criarPizza = async () => {
	await $fetch(`${config.public.apiBase}/pizzas`, { // Envia os dados do formulário para a API
		method: 'POST', // Método HTTP para criar um novo recurso
		body: pizzaForm.value // Envia os dados do formulário como corpo da requisição
	});

	refreshNuxtData(); // Atualiza os dados para refletir a nova pizza na lista
}

const cancelarCadastro = () => {
	exibirForm.value = false; // Esconde o formulário de registro
	pizzaForm.value = {nome: '', descricao: '', preco: ''}; // Limpa os dados do formulário
}
</script>

<style>

</style>