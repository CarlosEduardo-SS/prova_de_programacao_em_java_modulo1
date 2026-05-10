import java.util.Scanner;

public class questão9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        int maxvalue = 0;
        int mainvalue = 0;

        for(int i = 1; i <= 10; i++){
            System.out.println("digite um valor " + i + " :");
            int n = leitor.nextInt();

            if (i == 1) {
                maxvalue = n;
                mainvalue = n;
            }

            if (n > maxvalue) {
                maxvalue = n;
            }

            if (n < mainvalue) {
                mainvalue = n;
        }
        
     }
        System.out.println("o maior valor é: " + maxvalue);
        System.out.println("o menor valor é: " + mainvalue);

     leitor.close();
    }
}
