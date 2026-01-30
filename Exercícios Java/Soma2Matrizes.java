import java.util.Scanner;

public class Soma2Matrizes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a [][] = new int [2][2];
        int b [][] = new int [2][2];
        int c [][] = new int [2][2];
        for (int i = 0; i<2; i++){
            for(int j=0; j<2; j++){
                System.out.println("digite o valor da posição [" + (i+1) + "]" + "[" + (j+1) + "] da matriz A: ");
                a[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i<2; i++){
            for(int j=0; j<2; j++){
                System.out.println("digite o valor da posição [" + (i+1) + "]" + "[" + (j+1) + "] da matriz B: ");
                b[i][j] = sc.nextInt();
                c[i][j] = a[i][j]+b[i][j];
            }
        }
        System.out.println("Matriz C: ");
        for (int i = 0; i<2; i++){
            for(int j=0; j<2; j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
