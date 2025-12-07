package sorveteria.proxy;

import java.util.List;

public interface IReceita {
    List<String> obterIngredientes();
    Float obterCustoProducao(Funcionario funcionario);
}