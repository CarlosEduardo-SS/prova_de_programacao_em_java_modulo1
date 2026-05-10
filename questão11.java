import java.util.*;

public class questão11 {

  public static int somarArray(int[] array) {
      int soma = 0;

      for (int i = 0; i < array.length; i++) {
        soma += array[i];
      }
      return soma;
    }

  public static void main(String[] args) {
      Scanner leitor = new Scanner(System.in);

      System.out.print("Quantos valores você quer digitar? ");
      int a = leitor.nextInt();

      int[] numeros = new int[a];

        for (int i = 0; i < a; i++) {
          System.out.print("Digite o valor " + (i + 1) + ": ");
          numeros[i] = leitor.nextInt();
        }

      int soma = somarArray(numeros);

      System.out.println("Soma do array: " + soma);

      leitor.close();
  }
}