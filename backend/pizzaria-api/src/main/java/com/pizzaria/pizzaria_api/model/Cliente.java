package com.pizzaria.pizzaria_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cliente")
@Data
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_cliente;

	private String nome;
	
	private String telefone;

	private String endereco;

	private String bairro;

	@Column(name = "data_cadastro", insertable = false, updatable = false)
	private LocalDateTime dataCadastro;

	// Geters e Setters são gerados automaticamente pelo Lombok (@Data)
}