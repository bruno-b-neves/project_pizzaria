package com.pizzaria.pizzaria_api.controller;

import com.pizzaria.pizzaria_api.model.Pizza;           // Import correto
import com.pizzaria.pizzaria_api.repository.PizzaRepository; // Import correto
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@CrossOrigin(origins = "*") // para teste aceita qualquer origem.
@RestController // Anotação para indicar que esta classe é um controlador REST
@RequestMapping("/pizzas") // Define o caminho base para as requisições relacionadas a pizzas
public class PizzaController { // Nome da classe

    @Autowired // Injeção de dependência do repositório de pizzas
    private PizzaRepository repository; // Variável para acessar os métodos do repositório

    // Método para listar todas as pizzas (GET /pizzas)
    @GetMapping
    public List<Pizza> listarTodas() {
        // Retorna a lista de todas as pizzas do banco de dados
        return repository.findAll();
    }


    // Método para criar uma nova pizza (POST /pizzas)
    @PostMapping 
    public Pizza salvar(@RequestBody Pizza pizza) {
        // O @RequestBody indica que o corpo da requisição deve ser convertido para um objeto Pizza
        return repository.save(pizza); // Salva a nova pizza no banco de dados e retorna a pizza salva
    }

    // Método para atualizar uma pizza existente (PUT /pizzas/{id})
    @PutMapping("/{id}")
    public Pizza atualizar(@RequestBody Pizza pizza) {
        // Atualiza a pizza existente no banco de dados e retorna a pizza atualizada
        return repository.save(pizza); 
    }

    // Método para deletar uma pizza (DELETE /pizzas/{id}) 
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        // Deleta a pizza do banco de dados
        repository.deleteById(id);
    }
}