import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    String nome = "";
    int idade = 0;
    double altura = 0.0;
      
      System.out.print("Digite seu nome: ");
      nome = scanner.nextLine();

      System.out.print("Digite sua idade: ");
      idade = scanner.nextInt();

      System.out.print("Digite sua altura: ");
      altura = scanner.nextDouble();

      System.out.println("Ola " +nome+ ", voce tem " +altura+ "m de altura e " +idade+ " anos de vida!" );
      
      
   }
}