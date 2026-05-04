package com.pizzaria.pizzaria_api.controller;

import com.pizzaria.pizzaria_api.model.ItemPedido;           // Import correto
import com.pizzaria.pizzaria_api.repository.ItemPedidoRepository; // Import correto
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
@RequestMapping("/itens-pedido") // Define o caminho base para as requisições relacionadas a itens de pedido
public class ItemPedidoController { // Nome da classe

    @Autowired // Injeção de dependência do repositório de itens de pedido
    private ItemPedidoRepository repository; // Variável para acessar os métodos do repositório

    // Método para listar todos os itens de pedido (GET /itens-pedido)
    @GetMapping
    public List<ItemPedido> listarTodas() {
        // Retorna a lista de todos os itens de pedido do banco de dados
        return repository.findAll();
    }


    // Método para criar um novo item de pedido (POST /itens-pedido)
    @PostMapping 
    public ItemPedido salvar(@RequestBody ItemPedido itemPedido) {
        // O @RequestBody indica que o corpo da requisição deve ser convertido para um objeto ItemPedido
        return repository.save(itemPedido); // Salva o novo item de pedido no banco de dados e retorna o item salvo
    }

    // Método para atualizar um item de pedido existente (PUT /itens-pedido/{id})
    @PutMapping("/{id}")
    public ItemPedido atualizar(@RequestBody ItemPedido itemPedido) {
        // Atualiza o item de pedido existente no banco de dados e retorna o item atualizado
        return repository.save(itemPedido); 
    }

    // Método para deletar um item de pedido (DELETE /itens-pedido/{id}) 
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        // Deleta o item de pedido do banco de dados
        repository.deleteById(id);
    }
}