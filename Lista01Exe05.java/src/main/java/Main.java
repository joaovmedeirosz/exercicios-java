import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
   Scanner ler = new Scanner(System.in);

  double altura = 0.0;
  double peso = 0.0;
  double IMC = 0.0;

    System.out.print("Digite sua altura:");
    altura = ler.nextDouble();

    System.out.print("Digite seu peso: ");
    peso = ler.nextDouble();

    IMC = (peso / (altura * altura));
    System.out.println("IMC: "+IMC);
  }
}