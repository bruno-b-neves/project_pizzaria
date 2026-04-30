package com.pizzaria.pizzaria_api.controller;

import com.pizzaria.pizzaria_api.model.Cliente;           // Import correto
import com.pizzaria.pizzaria_api.repository.ClienteRepository; // Import correto
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@CrossOrigin(origins = "*") // para teste aceita qualquer origem.
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @GetMapping
    public List<Cliente> listarTodas() {
        return repository.findAll();
    }
}