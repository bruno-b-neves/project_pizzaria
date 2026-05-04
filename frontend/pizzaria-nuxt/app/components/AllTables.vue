<template>
<div class="bg-white shadow-lg rounded-2xl w-3/4 p-3">
	<ul class="list-none flex items-center justify-center w-full">
		<li class="py-2 px-3 border-e-2 border-gray-200 border-collapse">
			<button type="button" class="px-6 w-full text-center" @click="togglePizzas">Teste 1</button>
		</li>
		<li class="p-2 border-e-2 border-gray-200 border-collapse">
			<button type="button" class="px-6 text-center w-full" @click="toggleClientes">Teste 2</button>
		</li>
		<li class="p-2 border-e-2 border-gray-200 border-collapse">
			<button type="button" class="px-6 text-center w-full " @click="togglePedidos">Teste 3</button>
		</li>
	</ul>

	<div class="p-3">
		<Transition name="fade" mode="out-in">
			<KeepAlive>
				<div :key="showPizzas ? 'pizzas' : showClientes ? 'clientes' : showPedidos ? 'pedidos' : null">
					<PizzaTabela v-if="showPizzas" />
					<ClienteTabela v-else-if="showClientes" />
					<PedidoTabela v-else-if="showPedidos" />
					<div v-if="!showClientes && !showPizzas && !showPedidos" class="p-8 text-center text-slate-400">
						Selecione uma tabela para exibir.
					</div>
				</div>
			</KeepAlive>
		</Transition>
	</div>
</div>
</template>

<script setup>
import { KeepAlive } from 'vue';

const showPizzas = ref(false);
const showClientes = ref(false);
const showPedidos = ref(false);

const togglePizzas = () => {
	showPizzas.value = !showPizzas.value;
	if (showPizzas.value) showClientes.value = false; // Esconde clientes se pizzas for mostrado
	if (showPizzas.value) showPedidos.value = false; // Esconde pedidos se pizzas for mostrado
}

const toggleClientes = () => {
	showClientes.value = !showClientes.value;
	if (showClientes.value) showPizzas.value = false; // Esconde pizzas se clientes for mostrado
	if (showClientes.value) showPedidos.value = false; // Esconde pedidos se clientes for mostrado
}

const togglePedidos = () => {
	showPedidos.value = !showPedidos.value;
	if (showPedidos.value) showPizzas.value = false; // Esconde pizzas se pedidos for mostrado
	if (showPedidos.value) showClientes.value = false; // Esconde clientes se pedidos for mostrado
}
</script>

<style scoped>
/* Define a animação de suavidade (Fade) */
.fade-enter-active, .fade-leave-active {
	transition: opacity 0.3s ease;
}
.fade-enter-from, .fade-leave-to {
	opacity: 0;
}

.p-3 {
  min-height: 200px; 
  display: grid;
  grid-template-rows: 1fr;
}
</style>