<template>
	<div v-if="pedidos && pedidos.length > 0">
		<table class="w-full text-left border-collapse">
			<thead class="bg-gray-100 border-b">
				<tr>
					<th class="px-4 py-2 border-b"></th>
					<th class="px-4 py-2 border-b">Telefone</th>
					<th class="px-4 py-2 border-b">Preço Total</th>
					<th class="px-4 py-2 border-b">Status</th>
					<th class="px-4 py-2 border-b"></th>
				</tr>
			</thead>
			<tbody>
				<tr v-for="pedido in pedidos" :key="pedido.id_pedido" class="hover:bg-gray-50 border-b last:border-none transition">
					<td class="px-4 py-2 border-b">#{{ pedido.id_pedido }} - {{ pedido.cliente.nome }}</td>
					<td class="px-4 py-2 border-b">{{ pedido.cliente.telefone }}</td>
					<td class="px-4 py-2 border-b">{{ formatarPreco(pedido.preco_total) }}</td>
					<td class="px-4 py-2 border-b">{{ pedido.status}}</td>
					<td class="px-4 py-2 border-b">
						<button class="text-blue-500 hover:text-blue-700" @click="verDetalhes(pedido)">
							<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
								<path fill="currentColor" d="M12 16q1.875 0 3.188-1.312T16.5 11.5t-1.312-3.187T12 7T8.813 8.313T7.5 11.5t1.313 3.188T12 16m0-1.8q-1.125 0-1.912-.788T9.3 11.5t.788-1.912T12 8.8t1.913.788t.787 1.912t-.787 1.913T12 14.2m0 4.8q-3.35 0-6.113-1.8t-4.362-4.75q-.１２５-.２２５-.１８７-.４６２t-.０６３-.４８８t.０６３-.４８８t.１８７-.４６２q１．６-２．９５ ４．３６３-４．７５T１２ ４t６．１１３ １．８t４．３６２ ４．７５q．１２５．２２５．１８８．４６３t．０６２．４８７t－．０６２．４８８t－．１８８．４６２q－１．６ ２．９５－４．３６２ ４．７５T１２ １９"/></svg>
						</button>
						<button class="text-yellow-500 hover:text-yellow-700 mx-2" @click="updatePrice(pizza)">
							<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
								<path fill="currentColor" d="M4 21q-.425 0-.712-.288T3 20v-2.425q0-.4.15-.763t.425-.637L16.2 3.575q.3-.275.663-.425t.762-.15t.775.15t.65.45L20.425 5q.3.275.437.65T21 6.4q0 .4-.138.763t-.437.662l-12.6 12.6q-.275.275-.638.425t-.762.15zM17.6 7.8L19 6.4L17.6 5l-1.4 1.4z"/></svg>
						</button>
						<button class="text-red-500 hover:text-red-700" @click="deletePizza(pizza.id_pizza)">
							<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
								<path fill="currentColor" d="M7 21q-.825 0-1.412-.587T5 19V6H4V4h5V3h6v1h5v2h-1v13q0 .825-.587 1.413T17 21zm2-4h2V8H9zm4 0h2V8h-2z"/></svg>
						</button>
					</td>
				</tr>
			</tbody>
		</table>

		<PedidoModalPedido  :isOpen="modalAberto" :pedido="selectedPedido" @close="modalAberto = false" />
	</div>

	<div v-else-if="pending" class="p-8 text-center text-slate-400">
		Carregando clientes... <!-- Exibe uma mensagem de carregamento enquanto os dados estão sendo buscados -->
	</div>

	<div v-else-if="error" class="p-8 text-center text-red-500">
		Erro ao carregar clientes.
	</div>

	<div v-else class="flex flex-col flex-1 items-center justify-center p-12">
	</div>
</template>

<script setup>
// Importa as funções reativas e de ciclo de vida do Vue
import { ref, onMounted } from 'vue';

// Configurações de ambiente para acessar a API
const config = useRuntimeConfig();

// Estado para armazenar os pedidos
const pedidos = ref([]);
// Estado para controlar a abertura do modal de detalhes do pedido
const modalAberto = ref(false);
// Armazena o pedido selecionado para exibir no modal
const selectedPedido = ref(null); 

const pending = ref(true); // Começa como true porque a busca vai iniciar
const error = ref(null); // Função para buscar os pedidos da API

// Função para buscar os pedidos da API
const buscarPedidos = async () => {
	try {
		// Faz uma requisição GET para a API para obter os pedidos
		const data = await $fetch(`${config.public.apiBase}/pedidos`);
		// Armazena os pedidos no estado reativo
		pedidos.value = data;
	} catch (error) {
		// Exibe um erro no console caso a requisição falhe
		console.error('Erro ao buscar pedidos:', error);
	}
}

// Função para formatar o preço em reais - R$ 00,00
const formatarPreco = (preco) => {
	// Utiliza o método toLocaleString para formatar o número como moeda brasileira
	return preco.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
}

const verDetalhes = (pedido) => {
	selectedPedido.value = pedido; // Armazena o pedido selecionado
	modalAberto.value = true; // Abre o modal para exibir os detalhes do pedido
}

onMounted(() => {
	// Busca os pedidos quando o componente for montado
	buscarPedidos();
})
</script>