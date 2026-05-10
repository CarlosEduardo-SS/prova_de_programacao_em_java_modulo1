import java.util.Scanner;

public class questão6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite um número: ");

        int a = leitor.nextInt();

        for(int i = 0; i <= a; i++){
            System.out.println(i);
        }

        leitor.close();
    }
}
