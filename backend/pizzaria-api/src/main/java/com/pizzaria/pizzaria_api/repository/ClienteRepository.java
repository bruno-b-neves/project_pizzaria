package com.pizzaria.pizzaria_api.repository;

import com.pizzaria.pizzaria_api.model.Cliente; // Adicione esta linha
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}