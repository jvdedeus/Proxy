package org.example;

import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<Integer, Participante> participantes = new HashMap<>();

    public static Participante getParticipante(Integer matricula) {
        return participantes.get(matricula);
    }

    public static void addParticipante(Participante participante) {
        participantes.put(participante.getIncricao(), participante);
    }
}
