import java.util.Stack;
import java.util.Scanner;

public class Exercicio4VerificarExpressao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma expressão matemática:");
        String expressao = scanner.nextLine();

        boolean balanceada = parentesesBalanceados(expressao);

        if (balanceada) {
            System.out.println("Parênteses CORRETAMENTE balanceados.");
        } else {
            System.out.println("Parênteses DESBALANCEADOS. Verifique a expressão.");
        }

        scanner.close();
    }

    public static boolean parentesesBalanceados(String expressao) {
        Stack<Character> pilha = new Stack<>();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            if (c == '(') {
                pilha.push(c);
            } else if (c == ')') {
                if (pilha.isEmpty()) {
                    return false; // Tem ')' sem ter '(' correspondente
                }
                pilha.pop();
            }
        }

        // Se pilha estiver vazia, está balanceado
        return pilha.isEmpty();
    }
}
