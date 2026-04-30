package com.pizzaria.pizzaria_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pizza")
@Data
public class Pizza {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_pizza;

	private String nome;

	private String descricao;

	private BigDecimal preco;

	@Column(name = "data_registro", insertable = false, updatable = false)
	private LocalDateTime data_registro;

	// Geters e Setters são gerados automaticamente pelo Lombok (@Data)
}

