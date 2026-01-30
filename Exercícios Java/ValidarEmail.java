import java.util.Scanner;
public class ValidarEmail {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // pede o email do usuario:
        System.out.print("Digite seu email institucional da Fatec: ");
        String email = scanner.nextLine();

        try {
            // verifica se o email ira conter o dominio da fatec:
            if (email.endsWith("@fatec.sp.gov.br")) {
                System.out.println("Email válido! Acesso autorizado.");
            } else {
                // faz a exceção se o email não for o da fatec:
                throw new Exception("Erro: O email digitado não pertence à instituição.");
            }
        } catch (Exception e) {
            //mensagem de erro
            System.out.println(e.getMessage());
        } finally {
            
            scanner.close();
        }
    }
}