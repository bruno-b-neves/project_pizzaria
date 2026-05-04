<template>
  <div v-if="isOpen && pedido" class="fixed inset-0 z-50 flex items-center justify-center">
    
    <div class="fixed inset-0 bg-black opacity-75" @click="$emit('close')"></div>

    <div class="bg-white p-6 rounded-lg shadow-lg z-10 w-4/12">
      <h2 class="text-2xl font-bold mb-4">Detalhes do Pedido - #{{ pedido.id_pedido }}</h2>
      <p class="mb-4">Cliente: {{ pedido.cliente.nome }}</p>
			
			<hr>
			<div class="space-y-4">
				<div v-for="item in pedido.itens" :key="item.id_item_pedido" class="border-b pb-2">
					<p class="font-semibold">
            {{ item.quantidade }}x Pizza {{ item.pizza?.nome || 'Sabor não identificado' }}
          </p>
					<p v-if="item.obs_preparo" class="text-sm italic text-gray-500">
            Obs: {{ item.obs_preparo }}
          </p>
					<p class="text-sm text-right text-gray-600">
            Subtotal: {{ formatarPreco(item.preco_unit) }}
          </p>
				</div>
			</div>

			<div class="mt-6 pt-4 border-t-2 border-gray-100 flex justify-between items-center">
        <span class="text-xl font-bold">Total do Pedido:</span>
        <span class="text-2xl font-bold text-green-600">
          {{ formatarPreco(totalCalculado) }}
        </span>
      </div>
			<!-- <div v-for="item in pedido.itens" :key="item.id_item_pedido">
				{{ item.quantidade }}x Pizza {{ item.pizza?.nome || 'Não encontrada' }}
				<p v-if="item.obs_preparo" class="text-sm italic">Obs: {{ item.obs_preparo }}</p>
			</div> -->
      <button 
        @click="$emit('close')" 
        class="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
      >
        Fechar Modal
      </button>
    </div>
  </div>
</template>

<script setup>
// Importa a função computed do Vue para criar propriedades computadas
import { computed } from 'vue';

// Definimos a Prop que diz se está aberto ou não
const props = defineProps({
  isOpen: Boolean,
  pedido: Object
});

// Definimos o evento que avisa o pai para fechar
defineEmits(['close']);

// Propriedade computada para calcular o total do pedido com base nos itens
const totalCalculado = computed(() => {
	if (!props.pedido?.itens) return 0;

	return props.pedido.itens.reduce((acc, item) => {
		const preco = item.preco_unit || 0; // Preço unitário do item, ou 0 se não definido
		const quantidade = item.quantidade || 0; // Quantidade do item, ou 0 se não definido
		return acc + (preco * quantidade); // Soma o subtotal de cada item ao total acumulado
	}, 0);
});

// Função para formatar o preço em reais
const formatarPreco = (preco) => {
	// Utiliza o método toLocaleString para formatar o número como moeda brasileira
	return preco.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
}

</script>