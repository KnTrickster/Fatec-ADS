/*Fazer um programa que some dois números e realize o tratamento de exceções para números negativos e entradas incorretas (texto)*/
import java.util.Scanner;
public class SomaPositivaException {
    public static int somar(int a, int b) throws IllegalArgumentException {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Os números devem ser positivos");
        }
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1, n2, resultado;

        try {
            System.out.print("Digite o primeiro número: ");
            n1 = scanner.nextInt();
            System.out.print("Digite o segundo número: ");
            n2 = scanner.nextInt();

            resultado = somar(n1, n2);
            System.out.println("A soma é: " + resultado);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Sua entrada foi incorreta. Por favor, insira números inteiros e positivos.");
        } finally {
            System.out.println("Processo finalizado!");
            scanner.close(); 
        }
    }
}

