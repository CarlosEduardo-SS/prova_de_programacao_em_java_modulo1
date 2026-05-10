import java.util.HashMap;
import java.util.Scanner;

public class questão20 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        HashMap<Integer, String> produtos = new HashMap<Integer, String>();

        System.out.print("Quantos produtos vai cadastrar? ");
        int quantidade = leitor.nextInt();

        leitor.nextLine();

        for (int i = 0; i < quantidade; i++) {

            System.out.print("Código: ");
            int codigo = leitor.nextInt();

            leitor.nextLine();

            System.out.print("Nome do produto: ");
            String nome = leitor.nextLine();

            produtos.put(codigo, nome);
        }

        System.out.print("Digite um código: ");
        int codigoBusca = leitor.nextInt();

        if (produtos.containsKey(codigoBusca)) {

            System.out.println("Produto encontrado");
            System.out.println(produtos.get(codigoBusca));

        } else {

            System.out.println("Produto não encontrado");
        }

        leitor.close();
    }
}