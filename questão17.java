import java.util.Scanner;

public class questão17 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = leitor.nextInt();

        int contador = 0;

        for (int i = 1; i <= numero; i++) {

            if (numero % i == 0) {

                contador++;
            }
        }

        if (contador == 2) {

            System.out.println("O número é primo");

        } else {

            System.out.println("O número não é primo");
        }

        leitor.close();
    }
}