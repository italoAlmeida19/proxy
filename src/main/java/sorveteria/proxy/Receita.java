package sorveteria.proxy;

import java.util.Arrays;
import java.util.List;

public class Receita implements IReceita {

    private String sabor;
    private List<String> ingredientes;
    private Float custoProducao;


    public Receita(String sabor) {
        this.sabor = sabor;
        Receita objetoBD = BD.getReceita(sabor);
        this.ingredientes = objetoBD.ingredientes;
        this.custoProducao = objetoBD.custoProducao;
    }

    public Receita(String sabor, List<String> ingredientes, Float custoProducao) {
        this.sabor = sabor;
        this.ingredientes = ingredientes;
        this.custoProducao = custoProducao;
    }

    @Override
    public List<String> obterIngredientes() {
        return this.ingredientes;
    }

    @Override
    public Float obterCustoProducao(Funcionario funcionario) {
        return this.custoProducao;
    }
}