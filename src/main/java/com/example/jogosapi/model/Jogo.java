package com.example.jogosapi.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/* Aqui é a base do objeto, basicamente como queremos que
esse objeto seja, precisamos criar os setters e getters. */
@Entity
public class Jogo {

    /*
    Definir os dados como private, para outros não possuírem
    acesso
    */

    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private String genero;
    private String plataforma;
    private Integer nota;


    protected Jogo() {} // constructor do jogo

    Jogo(String nome, String genero, String plataforma, Integer nota) {
        this.nome = nome;
        this.genero = genero;
        this.plataforma = plataforma;
        this.nota = nota;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }
}
