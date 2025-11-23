import java.util.ArrayList;

class Produto {
    private String nome;
    private int vendas;

    public Produto(String nome, int vendas) {
        this.nome = nome;
        this.vendas = vendas;
    }

    public String getNome() {
        return nome;
    }

    public int getVendas() {
        return vendas;
    }

    @Override
    public String toString() {
        return nome + " - vendas: " + vendas;
    }
}

public class Exercicio10OrdenacaoProdutos {
    public static void main(String[] args) {
        ArrayList<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("Notebook", 150));
        produtos.add(new Produto("Celular", 300));
        produtos.add(new Produto("Fone de Ouvido", 120));
        produtos.add(new Produto("Mouse", 90));
        produtos.add(new Produto("Teclado", 200));

        System.out.println("Lista antes da ordenação:");
        for (Produto p : produtos) {
            System.out.println(p);
        }

        ordenarPorVendasDecrescente(produtos);

        System.out.println("\nLista após ordenação (mais vendidos primeiro):");
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    // Bubble Sort decrescente
    public static void ordenarPorVendasDecrescente(ArrayList<Produto> produtos) {
        int n = produtos.size();
        boolean trocou;

        do {
            trocou = false;
            for (int i = 0; i < n - 1; i++) {
                if (produtos.get(i).getVendas() < produtos.get(i + 1).getVendas()) {
                    Produto temp = produtos.get(i);
                    produtos.set(i, produtos.get(i + 1));
                    produtos.set(i + 1, temp);
                    trocou = true;
                }
            }
            n--; // otimização do bubble sort
        } while (trocou);
    }
}
