import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
     Scanner ler = new Scanner(System.in);

    double preco = 0.0 ; 
    int quantidade = 0 ;
    double precoTotal = 0.0 ;

    System.out.print("Digite o preco unitario :");
    preco = ler.nextDouble();

    System.out.print("Digite a quantidade :");
    quantidade = ler.nextInt();

    precoTotal = preco * quantidade ;

    System.out.println("Preco total: "+precoTotal );
    
  }
}