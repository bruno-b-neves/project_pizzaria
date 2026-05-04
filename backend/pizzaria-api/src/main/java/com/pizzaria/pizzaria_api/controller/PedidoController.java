package com.pizzaria.pizzaria_api.controller;

import com.pizzaria.pizzaria_api.model.Pedido;           // Import correto
import com.pizzaria.pizzaria_api.repository.PedidoRepository; // Import correto
import com.pizzaria.pizzaria_api.service.PedidoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@CrossOrigin(origins = "*") // para teste aceita qualquer origem.
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService; // Injetamos o service em vez do repository

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        // Chamamos a lógica do service que faz os cálculos
        return pedidoService.salvar(pedido);
    }

    @Autowired
    private PedidoRepository repository;

    @GetMapping
    public List<Pedido> listarTodas() {
        return repository.findAll();
    }

    
}