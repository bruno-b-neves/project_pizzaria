package com.pizzaria.pizzaria_api.service;

import com.pizzaria.pizzaria_api.model.ItemPedido;
import com.pizzaria.pizzaria_api.model.Pedido;
import com.pizzaria.pizzaria_api.model.Pizza;
import com.pizzaria.pizzaria_api.repository.PedidoRepository;
import com.pizzaria.pizzaria_api.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private PizzaRepository pizzaRepository;

    @Transactional
    public Pedido salvar(Pedido pedido) {
        BigDecimal totalPedido = BigDecimal.ZERO;

        for (ItemPedido item : pedido.getItens()) {
            // Busca a pizza para pegar o preço atual dela na tabela 'pizza'
            Pizza pizza = pizzaRepository.findById(item.getPizza().getId_pizza())
                    .orElseThrow(() -> new RuntimeException("Pizza não encontrada!"));

            // Define o preço do item baseado no valor da pizza no banco
            item.setPreco_unit(pizza.getPreco());
            
            // Vincula o item ao pedido (necessário para o JPA salvar a FK)
            item.setPedido(pedido);

            // Calcula subtotal (preco * quantidade) e soma ao total
            BigDecimal subtotal = item.getPreco_unit().multiply(new BigDecimal(item.getQuantidade()));
            totalPedido = totalPedido.add(subtotal);
        }

        // Define o total final somado
        pedido.setPreco_total(totalPedido);

        return pedidoRepository.save(pedido);
    }
}