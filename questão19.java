import java.util.ArrayList;
import java.util.Scanner;

public class questão19 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Integer> lista = new ArrayList<Integer>();

        int numero = 0;
        int soma = 0;

        System.out.println("Digite números");
        System.out.println("Digite -1 para parar");

        while (numero != -1) {

            System.out.print("Número: ");
            numero = leitor.nextInt();

            if (numero != -1) {

                lista.add(numero);

                soma = soma + numero;
            }
        }

        int maior = lista.get(0);
        int menor = lista.get(0);

        for (int i = 0; i < lista.size(); i++) {

            if (lista.get(i) > maior) {

                maior = lista.get(i);
            }

            if (lista.get(i) < menor) {

                menor = lista.get(i);
            }
        }

        double media = soma / lista.size();

        System.out.println("Média: " + media);
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);

        leitor.close();
    }
}