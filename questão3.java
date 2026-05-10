import java.util.Scanner;

public class questão3 {
     public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite o numero 1: ");
        int a = leitor.nextInt();

        System.out.println("digite o numero 2: ");
        int b = leitor.nextInt();

        double soma = a + b;
        double sub = a - b;
        double mult = a * b;
        double div = a / b;

        System.out.println("A soma dos números é: " + soma);
        System.out.println("A subtração dos números é: " + sub);
        System.out.println("A multiplicação dos números é: " + mult);
        System.out.println("A divisão dos números é: " + div);

        leitor.close();

    }
}
