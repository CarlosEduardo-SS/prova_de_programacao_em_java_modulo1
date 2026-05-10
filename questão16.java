import java.util.ArrayList;
import java.util.Scanner;

public class questão16 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Integer> lista = new ArrayList<Integer>();

        int numero = 0;

        System.out.println("Digite números");
        System.out.println("Digite -1 para parar");

        while (numero != -1) {

            System.out.print("Número: ");
            numero = leitor.nextInt();

            if (numero != -1) {

                if (lista.contains(numero) == false) {

                    lista.add(numero);
                }
            }
        }

        System.out.println("Números guardados:");

        for (int i = 0; i < lista.size(); i++) {

            System.out.println(lista.get(i));
        }

        leitor.close();
    }
}