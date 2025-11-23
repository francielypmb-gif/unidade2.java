import java.util.HashMap;
import java.util.Map;

public class Exercicio9MesclarMapas {
    public static void main(String[] args) {
        Map<String, Integer> inventario1 = new HashMap<>();
        inventario1.put("Notebook", 10);
        inventario1.put("Celular", 20);
        inventario1.put("Fone", 15);

        Map<String, Integer> inventario2 = new HashMap<>();
        inventario2.put("Celular", 5);
        inventario2.put("Mouse", 12);
        inventario2.put("Teclado", 7);

        Map<String, Integer> mesclado = mesclarInventarios(inventario1, inventario2);

        System.out.println("Inventário 1: " + inventario1);
        System.out.println("Inventário 2: " + inventario2);
        System.out.println("Inventário Mesclado: " + mesclado);
    }

    public static Map<String, Integer> mesclarInventarios(Map<String, Integer> mapa1, Map<String, Integer> mapa2) {
        Map<String, Integer> resultado = new HashMap<>();

        // Copia o primeiro mapa
        for (Map.Entry<String, Integer> entry : mapa1.entrySet()) {
            resultado.put(entry.getKey(), entry.getValue());
        }

        // Mescla o segundo
        for (Map.Entry<String, Integer> entry : mapa2.entrySet()) {
            String produto = entry.getKey();
            Integer quantidade = entry.getValue();

            if (resultado.containsKey(produto)) {
                // Conflito: soma as quantidades
                resultado.put(produto, resultado.get(produto) + quantidade);
            } else {
                resultado.put(produto, quantidade);
            }
        }

        return resultado;
    }
}