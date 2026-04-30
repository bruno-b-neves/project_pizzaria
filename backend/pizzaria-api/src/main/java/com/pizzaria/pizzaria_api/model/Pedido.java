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

	// Geters e Setters são gerados automaticamente pelo Lombok (@Data)
}