import java.util.Scanner;

public class questão7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite um número: ");

        int n = leitor.nextInt();
        int soma = 0;
        
        for(double i = 1; i <= n; i++){

        soma += i;

        }

        System.out.println(soma);
        System.out.println("O valor da soma dos numeros é: " + soma);

        leitor.close();
    }
}
