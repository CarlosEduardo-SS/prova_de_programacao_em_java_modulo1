import java.util.ArrayList;
import java.util.Scanner;

public class questão13 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 5; i++) {

            System.out.print("Digite um número: ");
            int valor = leitor.nextInt();

            numeros.add(valor);
        }

        for (int i = numeros.size() - 1; i >= 0; i--) {

            if (numeros.get(i) < 0) {
                numeros.remove(i);
            }
        }
       
        System.out.println("Valores restantes:");

        for (int numero : numeros) {
            System.out.println(numero);
        }

        leitor.close();
    }
}