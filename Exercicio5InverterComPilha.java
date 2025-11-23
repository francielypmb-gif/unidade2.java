import java.util.ArrayList;
import java.util.Stack;

public class Exercicio5InverterComPilha {
    public static void main(String[] args) {
        ArrayList<String> produtos = new ArrayList<>();
        produtos.add("Notebook");
        produtos.add("Celular");
        produtos.add("Fone de Ouvido");
        produtos.add("Mouse");
        produtos.add("Teclado");

        System.out.println("Lista original de produtos:");
        System.out.println(produtos);

        ArrayList<String> invertida = inverterComPilha(produtos);

        System.out.println("\nLista invertida usando pilha:");
        System.out.println(invertida);
    }

    public static ArrayList<String> inverterComPilha(ArrayList<String> lista) {
        Stack<String> pilha = new Stack<>();

        // Empilha todos os elementos
        for (String item : lista) {
            pilha.push(item);
        }

        ArrayList<String> invertida = new ArrayList<>();

        // Desempilha para inverter
        while (!pilha.isEmpty()) {
            invertida.add(pilha.pop());
        }

        return invertida;
    }
}