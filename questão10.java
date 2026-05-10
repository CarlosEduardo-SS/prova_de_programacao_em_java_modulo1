import java.util.Scanner;

public class questão10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int i = 0;
        
        while (true) {
            System.out.println("digite um número: ");
            int a = leitor.nextInt();

            if (a == 0) {
                break;
            }
            i += a;
        }

        System.out.println("a soma dos numero digitados é: " + i);
        leitor.close();
    }
}
