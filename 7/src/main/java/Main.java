 import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    double km = 0.0;
    double ms = 0.0;

    System.out.println("Digite uma velocidade em Km/h: ");
    km = ler.nextDouble();

    ms = (km / 3.6);

    System.out.println("A velocidade em m/s é: " +ms);

  }
} 