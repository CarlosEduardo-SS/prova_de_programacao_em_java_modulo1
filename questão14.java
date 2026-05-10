import java.util.ArrayList;
import java.util.Scanner;

public class questão14 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Integer> lista = new ArrayList<>();
        ArrayList<Integer> semRepetidos = new ArrayList<>();

        System.out.println("Quantos números deseja digitar?");
        int quantidade = leitor.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um número: ");
            int numero = leitor.nextInt();

            lista.add(numero);

            if (!semRepetidos.contains(numero)) {
                semRepetidos.add(numero);
            }
        }

        System.out.println("Lista sem números repetidos:");
        System.out.println(semRepetidos);

        leitor.close();
    }
}