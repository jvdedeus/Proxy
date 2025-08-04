package org.example;

import java.util.List;

public class ParticipanteProxy implements IParticipante{

    private Integer incricao;
    private Participante participante;

    public ParticipanteProxy(Integer incricao) {
        this.incricao = incricao;
    }

    @Override
    public List<String> obterDadosPessoais(Funcionario funcionario) {
        if (!funcionario.isAvaliador()) {
            throw new IllegalArgumentException("Funcionário não autorizado");
        }
        if (this.participante == null) {
            this.participante = new Participante(this.incricao);
        }
        return this.participante.obterDadosPessoais(funcionario);
    }
}
