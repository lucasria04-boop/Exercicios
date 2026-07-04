import java.util.Scanner;
public class ExemploWhile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        System.out.println("Digite o número 0 para sair");
        numero  = scanner.nextInt();
        
        while(numero != 0){
            System.out.println("Você digitou " + numero);
            System.out.println("Digite 0 para sair");
            numero  = scanner.nextInt();
        }

        System.out.println("Programa encerrado");
        scanner.close();

    }
}
