package com.pizzaria.pizzaria_api.repository;

import com.pizzaria.pizzaria_api.model.ItemPedido; // Adicione esta linha
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Integer> {
}