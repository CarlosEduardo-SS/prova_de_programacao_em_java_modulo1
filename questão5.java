import java.util.Scanner;

public class questão5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite a nota a: ");
        double a = leitor.nextDouble();

        System.out.println("digite a nota b: ");
        double b = leitor.nextDouble();

        System.out.println("digite a nota c: ");
        double c = leitor.nextDouble();

        double soma = a + b + c;

        double media = soma / 3; 

        System.out.println("A média aritmética é: " + media);

        if (media >= 7) {
            System.out.println("Aprovado");
        }

        else{
            System.out.println("Reprovado");
        }


        leitor.close();
    }
}
