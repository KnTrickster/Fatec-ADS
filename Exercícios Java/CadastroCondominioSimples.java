import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

// exceção personalizada
class ValidacaoException extends Exception {
    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}

// classe para representar uma pessoa
class Pessoa {
    String nome;
    String email;
    LocalDate dataNascimento;
    String telefone;

    public Pessoa(String nome, String email, LocalDate dataNascimento, String telefone) {
        this.nome = nome;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Email: " + email + ", Data de Nascimento: " + dataNascimento + ", Telefone: " + telefone;
    }
}

// classe para representar um veículo
class Veiculo {
    String placa;
    String modelo;
    String marca;

    public Veiculo(String placa, String modelo, String marca) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Placa: " + placa + ", Modelo: " + modelo + ", Marca: " + marca;
    }
}

public class CadastroCondominioSimples {
    static ArrayList<Pessoa> pessoas = new ArrayList<>();
    static ArrayList<Veiculo> veiculos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Cadastrar Pessoa");
            System.out.println("2. Cadastrar Veículo");
            System.out.println("3. Listar Pessoas");
            System.out.println("4. Listar Veículos");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            String opcao = scanner.nextLine();

            try {
                if (opcao.equals("1")) {
                    cadastrarPessoa();
                } else if (opcao.equals("2")) {
                    cadastrarVeiculo();
                } else if (opcao.equals("3")) {
                    listarPessoas();
                } else if (opcao.equals("4")) {
                    listarVeiculos();
                } else if (opcao.equals("5")) {
                    System.out.println("Saindo do programa...");
                    break;
                } else {
                    System.out.println("Opção inválida, tente novamente.");
                }
            } catch (ValidacaoException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    static void cadastrarPessoa() throws ValidacaoException {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o email: ");
        String email = scanner.nextLine();
        if (!email.contains("@") || !email.contains(".")) {
            throw new ValidacaoException("Email inválido! Certifique-se de incluir '@' e '.'");
        }

        System.out.print("Digite a data de nascimento (formato: dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        LocalDate dataNascimento;
        try {
            dataNascimento = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            throw new ValidacaoException("Formato de data inválido! Use o formato dd/MM/yyyy.");
        }

        if (LocalDate.now().minusYears(18).isBefore(dataNascimento)) {
            throw new ValidacaoException("A pessoa deve ter pelo menos 18 anos.");
        }

        System.out.print("Digite o telefone: ");
        String telefone = scanner.nextLine();

        Pessoa pessoa = new Pessoa(nome, email, dataNascimento, telefone);
        pessoas.add(pessoa);
        System.out.println("Pessoa cadastrada com sucesso!");
    }

    static void cadastrarVeiculo() throws ValidacaoException {
        System.out.print("Digite a placa (formato AAA-1234 ou AAA1B22): ");
        String placa = scanner.nextLine();
        if (!placa.matches("^[A-Z]{3}-\\d{4}$") && !placa.matches("^[A-Z]{3}\\d[A-Z]\\d{2}$")) {
            throw new ValidacaoException("Placa inválida! Use o formato AAA-1234 ou AAA1B22.");
        }

        System.out.print("Digite o modelo do veículo: ");
        String modelo = scanner.nextLine();

        System.out.print("Digite a marca do veículo: ");
        String marca = scanner.nextLine();

        Veiculo veiculo = new Veiculo(placa, modelo, marca);
        veiculos.add(veiculo);
        System.out.println("Veículo cadastrado com sucesso!");
    }

    static void listarPessoas() {
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            System.out.println("\nPessoas cadastradas:");
            for (Pessoa pessoa : pessoas) {
                System.out.println(pessoa);
            }
        }
    }

    static void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
        } else {
            System.out.println("\nVeículos cadastrados:");
            for (Veiculo veiculo : veiculos) {
                System.out.println(veiculo);
}}}}