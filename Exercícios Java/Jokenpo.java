/*Faça um jogo de Jokenpô entre humano e máquina, em que o usuário seja obrigado a usar uma jogada e ser notificado caso a entrada não corresponda a "pedra", "papel" ou "tesoura" */
import java.util.Scanner;
import java.util.Random;
public class Jokenpo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random jogada = new Random();
        String jogador;

        while (true) {
            try {
                System.out.println("Vamos jogar Jokenpo! Escolha: pedra, papel ou tesoura?");
                jogador = sc.nextLine().trim().toLowerCase(); 

                if (jogador.equals("pedra") || jogador.equals("papel") || jogador.equals("tesoura")) {
                    break; 
                } else {
                    throw new Exception("Ocorreu algum erro na sua entrada! Digite novamente. Pedra, papel ou tesoura?");
                } 
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        int maquina = jogada.nextInt(3);
        String[] opcoes = {"pedra", "papel", "tesoura"};
        String escolhaMaquina = opcoes[maquina];
        System.out.println("Você escolheu: " + jogador);
        System.out.println("A máquina escolheu: " + escolhaMaquina);

        if (jogador.equals(escolhaMaquina)) {
            System.out.println("Deu em empate!");
        } else if ((jogador.equals("pedra") && escolhaMaquina.equalsIgnoreCase("tesoura")) ||
                   (jogador.equals("papel") && escolhaMaquina.equalsIgnoreCase("pedra")) ||
                   (jogador.equals("tesoura") && escolhaMaquina.equalsIgnoreCase("papel"))) {
            System.out.println("Vitória sua! Parabéns!");
        } else {
            System.out.println("Oh... você perdeu para a máquina.");
        }

        sc.close();
    }
}


