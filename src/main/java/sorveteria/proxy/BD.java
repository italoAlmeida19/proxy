package sorveteria.proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<String, Receita> receitas = new HashMap<>();

    public static Receita getReceita(String sabor) {
        return receitas.get(sabor);
    }

    public static void addReceita(Receita receita, String sabor) {
        receitas.put(sabor, receita);
    }
}