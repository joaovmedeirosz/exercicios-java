  import java.util.Scanner;

  public class Main {
  public static void main(String[] args) {
  Scanner ler = new Scanner (System.in);

    
  double temperatura = (0.0);
  double fahrenheit = (0.0);

 System.out.print("Digite uma temperatura em °C: ");
 temperatura = ler.nextDouble();
    
 fahrenheit = (temperatura*1.8) +38; 
    
 System.out.println("Temperatura em F°:"+fahrenheit);
  }
}