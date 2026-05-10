import java.util.HashMap;
import java.util.Scanner;

public class questão18 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        HashMap<String, Double> alunos = new HashMap<String, Double>();

        System.out.print("Quantos alunos vai cadastrar? ");
        int quantidade = leitor.nextInt();

        leitor.nextLine();

        for (int i = 0; i < quantidade; i++) {

            System.out.print("Nome: ");
            String nome = leitor.nextLine();

            System.out.print("Nota: ");
            double nota = leitor.nextDouble();

            leitor.nextLine();

            alunos.put(nome, nota);
        }

        System.out.println("Alunos cadastrados:");

        for (String nome : alunos.keySet()) {

            System.out.println(nome + " - " + alunos.get(nome));
        }

        leitor.close();
    }
}