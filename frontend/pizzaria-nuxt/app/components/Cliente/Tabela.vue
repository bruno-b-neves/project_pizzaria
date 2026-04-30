<template>
	<table v-if="clientes && clientes.length > 0" class="w-full text-left border-collapse">
		<thead class="bg-gray-100 border-b">
			<tr>
				<th class="px-4 py-2 border-b">ID</th>
				<th class="px-4 py-2 border-b">Nome</th>
				<th class="px-4 py-2 border-b">Telefone</th>
				<th class="px-4 py-2 border-b">Endereço</th>
				<th class="px-4 py-2 border-b">Data de Cadastro</th>
				<th class="px-4 py-2 border-b">Ações</th>
			</tr>
		</thead>
		<tbody>
			<tr v-for="cliente in clientes" :key="cliente.id_cliente" class="hover:bg-gray-50 border-b last:border-none transition">
				<td class="px-4 py-2 border-b">{{ cliente.id_cliente }}</td>
				<td class="px-4 py-2 border-b">{{ cliente.nome }}</td>
				<td class="px-4 py-2 border-b">{{ cliente.telefone }}</td>
				<td class="px-4 py-2 border-b">{{ cliente.endereco }}</td>
				<td class="px-4 py-2 border-b">{{ cliente.data_cadastro }}</td>
				<td class="px-4 py-2 border-b">
					<button class="text-blue-500 hover:text-blue-700">
						<svg xmlns="http://www.w3.org/2000/svg" width="22" height="22" viewBox="0 0 24 24">
							<path fill="currentColor" d="M12 16q1.875 0 3.188-1.312T16.5 11.5t-1.312-3.187T12 7T8.813 8.313T7.5 11.5t1.313 3.188T12 16m0-1.8q-1.125 0-1.912-.788T9.3 11.5t.788-1.912T12 8.8t1.913.788t.787 1.912t-.787 1.913T12 14.2m0 4.8q-3.35 0-6.113-1.8t-4.362-4.75q-.125-.225-.187-.462t-.063-.488t.063-.488t.187-.462q1.6-2.95 4.363-4.75T12 4t6.113 1.8t4.362 4.75q.125.225.188.463t.062.487t-.062.488t-.188.462q-1.6 2.95-4.362 4.75T12 19"/></svg>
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
const config = useRuntimeConfig();

// Buscar lista de clientes
const { data: clientes, pending, error } = await useFetch(`${config.public.apiBase}/clientes`);
</script>

<style>

</style>