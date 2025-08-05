import java.util.Scanner;

public class nome {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário que insira o nome e lê a entrada
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        // Imprime a saudação com o nome informado pelo usuário
        System.out.println("Olá, " + nome + "!");

        // Fecha o scanner para evitar vazamentos de recursos
      
    }
}
