import java.util.ArrayList;
import java.util.Scanner;

public class questão15 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Integer> lista = new ArrayList<>();

        System.out.println("Quantos números deseja digitar?");
        int quantidade = leitor.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um número: ");
            int numero = leitor.nextInt();

            lista.add(numero);
        }

        System.out.println("Quantidade de ocorrências:");

        for (int i = 0; i < lista.size(); i++) {

            int numeroAtual = lista.get(i);
            int contador = 0;

            for (int a = 0; a < lista.size(); a++) {

                if (lista.get(a) == numeroAtual) {
                    contador++;
                }
            }

            boolean jaMostrado = false;

            for (int a = 0; a < i; a++) {

                if (lista.get(a) == numeroAtual) {
                    jaMostrado = true;
                }
            }

            if (!jaMostrado) {
                System.out.println(numeroAtual + " aparece " + contador + " vezes.");
            }
        }

        leitor.close();
    }
}