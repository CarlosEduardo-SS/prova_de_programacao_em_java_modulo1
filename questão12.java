import java.util.Scanner;

public class questão12 {
    public static void main(String[] args) {
        
        int[] numeros = new int[5];
        Scanner leitor = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            numeros[i] = leitor.nextInt();
        }

        System.out.println("Números pares:");
        for (int i = 0; i < 5; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            }
        }

        leitor.close();
    }
}
