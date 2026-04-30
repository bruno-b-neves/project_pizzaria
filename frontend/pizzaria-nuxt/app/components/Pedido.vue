<template>
	<h1>Lista de Pedidos</h1>
	<ul v-if="!pending && !error">
		<li v-for="pedido in pedidos" :key="pedido.id">
			{{ pedido.cliente?.nome }} - {{ pedido.cliente?.telefone }} - {{ pedido.observacoes != '' ? pedido.observacoes : '' }}
		</li>
	</ul>
	<p v-else-if="pending">Carregando...</p>
	<p v-else-if="error">Erro ao carregar os pedidos: {{ error }}</p>
</template>

<script setup>
const config = useRuntimeConfig();
const { 
	data: pedidos,
	pending, 
	error 
} = await useFetch(`${config.public.apiBase}/pedidos`);
</script>

<style>

</style>