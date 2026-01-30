import java.util.Scanner;

public class VetorMaiorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int vetor[] = new int[6];
        for (int i=0; i<6; i++){
            vetor[i] = sc.nextInt();
        }
        int maior = vetor[0];
        int menor = vetor[0];

        for (int i=0; i<6; i++){
            if (vetor[i]>maior){
                maior = vetor[i];
            }
        }
        for (int i=0; i<6; i++){
            if (vetor[i]<menor){
                menor = vetor[i];
            }
        }
        System.out.println("Maior numero do vetor: "+ maior + "\n Menor numero do vetor: " + menor);
        sc.close();
    }
}
