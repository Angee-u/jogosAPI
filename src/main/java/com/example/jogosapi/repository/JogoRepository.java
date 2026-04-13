package com.example.jogosapi.repository;

import com.example.jogosapi.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface JogoRepository extends JpaRepository<Jogo, Long> {
}
