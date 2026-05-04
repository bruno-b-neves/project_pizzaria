package com.pizzaria.pizzaria_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
@Data
public class Pedido {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_pedido;
	
	@ManyToOne
	@JoinColumn(name = "id_cliente", nullable = false)
	private Cliente cliente;
	private String observacoes;
	private BigDecimal preco_total;
	private String status;

	@Column(name = "data_pedido", insertable = false, updatable = false)
	private LocalDateTime dataPedido;

	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
	private java.util.List<ItemPedido> itens;

	public BigDecimal getPrecoCalculado() {
		if (itens == null) return BigDecimal.ZERO; // Se não houver itens, o preço é zero
		return itens.stream()
			.map(item -> item.getPreco_unit().multiply(BigDecimal.valueOf(item.getQuantidade()))) // Calcula o preço total de cada item.
			.reduce(BigDecimal.ZERO, BigDecimal::add); // Soma todos os preços.
	}
}