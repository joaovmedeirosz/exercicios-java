import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    //Declaração de Variaveis
    double n1 = 0.0;
    double n2 = 0.0;
    double soma = 0.0;

    //Entrada de Dados
    System.out.println("digite um numero 1: ");
    n1 = ler.nextDouble();

      System.out.println("digite numero 2:");
    n2 = ler.nextDouble();

    soma = n1 + n2;
    System.out.println("a soma é:" +soma);
  }
}