import java.util.Scanner;

// exceção personalizada
class InformacaoInvalidaException extends Exception {
    public InformacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}

public class CadastroCPFEstado {
    
    // lista de estados validados
    private static final String[] ESTADOS_VALIDOS = {
        "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS",
        "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", 
        "SP", "SE", "TO"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            
            System.out.print("Digite o CPF (11 números): ");
            String cpf = scanner.nextLine();

            // verifica se o CPF é válido (11 dígitos numéricos)
            if (cpf.length() != 11 || !cpf.matches("\\d+")) {
                throw new InformacaoInvalidaException("CPF inválido. Ele deve conter exatamente 11 números.");
            }

            
            System.out.print("Digite a sigla do estado (ex.: SP, RJ): ");
            String estado = scanner.nextLine().toUpperCase();
          
            boolean estadoValido = false;
            for (String sigla : ESTADOS_VALIDOS) {
                if (sigla.equals(estado)) {
                    estadoValido = true;
                    break;
                }
            }

            if (!estadoValido) {
                throw new InformacaoInvalidaException("Estado inválido. Digite uma sigla válida, como SP ou RJ.");
            }
           
            int nonoDigito = Character.getNumericValue(cpf.charAt(8));  // o nono dígito é o 9º número do CPF
            if (!verificaNonoDigitoEstado(nonoDigito, estado)) {
                throw new InformacaoInvalidaException(
                    "O nono dígito do CPF não corresponde ao estado informado."
                );
            }
         
            System.out.println("Informações válidas! CPF: " + cpf + ", Estado: " + estado);

        } catch (InformacaoInvalidaException e) {
            
            System.out.println("Erro: " + e.getMessage());
        } finally {
            
            scanner.close();
        }
    }

    //verifica o nono dígito do CPF e o estado
    private static boolean verificaNonoDigitoEstado(int nonoDigito, String estado) {
        switch (nonoDigito) {
            case 1:
                return estado.equals("DF") || estado.equals("GO") || estado.equals("MS") || estado.equals("MT") || estado.equals("TO");
            case 2:
                return estado.equals("AC") || estado.equals("AM") || estado.equals("AP") || estado.equals("PA") || estado.equals("RO") || estado.equals("RR");
            case 3:
                return estado.equals("CE") || estado.equals("MA") || estado.equals("PI");
            case 4:
                return estado.equals("AL") || estado.equals("PB") || estado.equals("PE") || estado.equals("RN");
            case 5:
                return estado.equals("BA") || estado.equals("SE");
            case 6:
                return estado.equals("MG");
            case 7:
                return estado.equals("ES") || estado.equals("RJ");
            case 8:
                return estado.equals("SP");
            case 9:
                return estado.equals("PR") || estado.equals("SC");
            case 0:
                return estado.equals("RS");
            default:
                return false;
        } 
    }
}
