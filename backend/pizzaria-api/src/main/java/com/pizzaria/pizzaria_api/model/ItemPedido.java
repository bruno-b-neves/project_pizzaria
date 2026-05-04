package com.pizzaria.pizzaria_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "item_pedido")
@Data
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_item_pedido;

    private Integer quantidade;

    @Column(name = "preco_unit")
    private BigDecimal preco_unit;
    private String obs_preparo;

	@ManyToOne
	@JoinColumn(name = "id_pizza")
    private Pizza pizza; // Se você não tiver a Entidade Pizza mapeada ainda, pode usar Integer

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    @JsonIgnore // MUITO IMPORTANTE: evita que o Java entre em loop infinito ao gerar o JSON
    private Pedido pedido;
}