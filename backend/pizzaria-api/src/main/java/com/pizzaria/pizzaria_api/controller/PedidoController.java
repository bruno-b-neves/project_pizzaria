package com.pizzaria.pizzaria_api.controller;

import com.pizzaria.pizzaria_api.model.Pedido;           // Import correto
import com.pizzaria.pizzaria_api.repository.PedidoRepository; // Import correto
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@CrossOrigin(origins = "*") // para teste aceita qualquer origem.
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @GetMapping
    public List<Pedido> listarTodas() {
        return repository.findAll();
    }
}