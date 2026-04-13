package com.example.jogosapi.controller;

import java.util.List;
import com.example.jogosapi.model.Jogo;

import com.example.jogosapi.repository.JogoRepository;
import exception.JogoNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
public class JogoController {
    private final JogoRepository repository;

    JogoController(JogoRepository repository) { this.repository = repository;}

    //Retorna tudo (repository faz o trabalho de trazer tudo do banco (CRUD)
    @GetMapping("/jogos")
    List<Jogo> all() { return repository.findAll();}


    //Salvar um jogo
    @PostMapping("/jogos")
    Jogo newJogo(@RequestBody Jogo newJogo) {return repository.save(newJogo);}

    //Buscar um jogo por {Id}
    @GetMapping("/jogos/{id}")
    Jogo one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new JogoNotFoundException(id));
    }

    //Atualiza
    @PutMapping("/jogos/{id}")
    Jogo replaceJogo(@RequestBody Jogo newJogo, @PathVariable Long id) {
        return repository.findById(id)
                .map(jogo -> {
                    jogo.setNome(newJogo.getNome());
                    jogo.setGenero(newJogo.getGenero());
                    jogo.setNota(newJogo.getNota());
                    jogo.setPlataforma(newJogo.getPlataforma());

                    return repository.save(jogo);
                })
                .orElseGet(() -> {
                    return repository.save(newJogo);
                });
    }

    //Deletar
    @DeleteMapping("/jogos/{id}")
    void deleteJogo(@PathVariable Long id) {repository.deleteById(id);}
}
