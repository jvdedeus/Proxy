import org.example.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ParticipanteProxyTest {

    @BeforeEach
    void setUp() {
        BD.addParticipante(new Participante(123, "João Silva", "Juiz de Fora"));
    }

    @Test
    void deveRetornarExcecaoFuncionarioNaoAutorizado() {
        try {
            Funcionario funcionario = new Funcionario("Maria", false);
            IParticipante participante = new ParticipanteProxy(123);

            participante.obterDadosPessoais(funcionario);
            fail("Deveria ter lançado uma exceção");
        } catch (IllegalArgumentException e) {
            assertEquals("Funcionário não autorizado", e.getMessage());
        }
    }

    @Test
    void deveRetornarDadosPessoaisFuncionarioAutorizado() {
        Funcionario funcionario = new Funcionario("Carlos", true);
        IParticipante participante = new ParticipanteProxy(123);

        assertEquals(Arrays.asList("João Silva", "Juiz de Fora"), participante.obterDadosPessoais(funcionario));
    }
}
