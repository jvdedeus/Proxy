package org.example;

public class Funcionario {
    private String nome;
    private Boolean avaliador;

    public Funcionario(String nome, Boolean avaliador) {
        this.nome = nome;
        this.avaliador = avaliador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isAvaliador() {
        return avaliador;
    }

    public void setAvaliador(Boolean avaliador) {
        this.avaliador = avaliador;
    }
}
