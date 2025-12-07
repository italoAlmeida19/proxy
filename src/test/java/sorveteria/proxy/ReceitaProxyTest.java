package sorveteria.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReceitaProxyTest {

    @BeforeEach
    void setUp() {
        BD.addReceita(new Receita("Chocolate", Arrays.asList("Leite", "Cacau", "Açúcar"), 10.0f), "Chocolate");
        BD.addReceita(new Receita("Morango", Arrays.asList("Leite", "Morango Fresco", "Leite Condensado"), 12.0f), "Morango");
    }

    @Test
    void deveRetornarIngredientesReceita() {
        ReceitaProxy receita = new ReceitaProxy("Chocolate");

        assertEquals(Arrays.asList("Leite", "Cacau", "Açúcar"), receita.obterIngredientes());
    }

    @Test
    void deveRetornarCustoProducaoParaFuncionarioAutorizado() {
        Funcionario gerente = new Funcionario("Carlos", true);
        ReceitaProxy receita = new ReceitaProxy("Morango");

        assertEquals(12.0f, receita.obterCustoProducao(gerente));
    }

    @Test
    void deveRetornarExcecaoUsuarioNaoAutorizadoConsultarCusto() {
        try {
            Funcionario atendente = new Funcionario("Ana", false);
            ReceitaProxy receita = new ReceitaProxy("Morango");

            receita.obterCustoProducao(atendente);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Funcionário não autorizado", e.getMessage());
        }
    }
}