package org.example;

import java.util.Arrays;
import java.util.List;

public class Participante implements IParticipante{
    private Integer incricao;
    private String nome;
    private String cidade;

    public Participante(int incricao) {
        this.incricao = incricao;
        Participante objeto = BD.getParticipante(incricao);
        this.nome = objeto.nome;
        this.cidade = objeto.cidade;
    }

    public Participante(Integer incricao, String nome, String cidade) {
        this.incricao = incricao;
        this.nome = nome;
        this.cidade = cidade;
    }

    public Integer getIncricao() {
        return incricao;
    }

    @Override
    public List<String> obterDadosPessoais(Funcionario funcionario) {
        return Arrays.asList(this.nome, this.cidade);
    }
}
