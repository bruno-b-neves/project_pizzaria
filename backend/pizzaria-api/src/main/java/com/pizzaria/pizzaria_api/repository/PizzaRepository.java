package com.pizzaria.pizzaria_api.repository;

import com.pizzaria.pizzaria_api.model.Pizza; // Adicione esta linha
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Integer> {
}