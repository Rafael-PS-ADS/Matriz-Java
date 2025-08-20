import java.util.Scanner;

public class Matrizteste2 {
    public static void main(String[] args) {
        int[][] matriz1 = new int[2][2];
        int[][] matriz2 = new int[2][2];
        int[][] matriz3 = new int[2][2];
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Soma de Matrizes\n");
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                System.out.printf("Insira o elemento [%d][%d] da matriz 1: ", linha + 1, coluna + 1);
                matriz1[linha][coluna] = entrada.nextInt();
            }
        }
        
        System.out.println("\nA Matriz 1 ficou: \n");
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                System.out.printf("\t %d \t", matriz1[linha][coluna]);
            }
            System.out.println("");
        }
        
        System.out.println("\n");
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                System.out.printf("Insira o elemento [%d][%d] da matriz 2: ", linha + 1, coluna + 1);
                matriz2[linha][coluna] = entrada.nextInt();
            }
        }
        
        System.out.println("\nA Matriz 2 ficou: \n");
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                System.out.printf("\t %d \t", matriz2[linha][coluna]);
            }
            System.out.println();
        }
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                matriz3[linha][coluna] = matriz1[linha][coluna] + matriz2[linha][coluna];
            }
        }
        
        System.out.println("\nA Matriz 3 ficou: \n");
        
        for(int linha = 0; linha < 2; linha++) {
            for(int coluna = 0; coluna < 2; coluna++) {
                System.out.printf("\t %d \t", matriz3[linha][coluna]);
            }
            System.out.println();
        }
    }
}