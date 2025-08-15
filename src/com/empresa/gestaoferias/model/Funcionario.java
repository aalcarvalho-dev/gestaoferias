package com.empresa.gestaoferias.model;

public class Funcionario {
    private int id;
    private String nome;
    private static int count = 0;
    
    public Funcionario(String nome) {
        this.id = ++count;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Funcionario [id=" + id + ", nome=" + nome + "]";
    }
    
    
}
