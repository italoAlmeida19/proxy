package sorveteria.proxy;

import java.util.List;

public class ReceitaProxy implements IReceita {

    private Receita receita;
    private String sabor;

    public ReceitaProxy(String sabor) {
        this.sabor = sabor;
    }

    @Override
    public List<String> obterIngredientes() {
        if (this.receita == null) {
            this.receita = new Receita(this.sabor);
        }
        return this.receita.obterIngredientes();
    }

    @Override
    public Float obterCustoProducao(Funcionario funcionario) {
        if (!funcionario.isAutorizado()) {
            throw new IllegalArgumentException("Funcionário não autorizado");
        }
        if (this.receita == null) {
            this.receita = new Receita(this.sabor);
        }
        return this.receita.obterCustoProducao(funcionario);
    }
}