import java.util.Scanner;;

public class questão2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("Digite seu nome: ");
        
        String nome = leitor.nextLine();

        System.out.println("Olá, " + nome);

        leitor.close();
    }
}
