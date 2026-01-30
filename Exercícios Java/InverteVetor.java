import java.util.Scanner;

public class InverteVetor {
    public static void main(String[] args) {
        int vetor[] = new int[3];
        Scanner sc = new Scanner(System.in);
        for (int i=0; i<3; i++){
            vetor[i] = sc.nextInt();
        }
        for(int i=2; i>=0; i--){
            System.out.println(vetor[i]);
        }
        sc.close();
    }
}
