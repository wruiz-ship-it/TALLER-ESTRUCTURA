package src.Matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio_13 {
    // Ejercicio 13 - Inicializar matriz n x n, determinar si es simétrica e imprimir esquinas.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.print("Tamaño n (matriz n x n): ");
        int n = scanner.nextInt();
        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matriz[i][j] = aleatorio.nextInt(101) - 50;

        boolean simetrica = true;
        for (int i = 0; i < n && simetrica; i++)
            for (int j = 0; j < n; j++)
                if (matriz[i][j] != matriz[j][i]) { simetrica = false; break; }

        System.out.println("¿Es simétrica? " + simetrica);
        System.out.println("Esquinas:");
        System.out.println("Superior izquierda: " + matriz[0][0]);
        System.out.println("Superior derecha: " + matriz[0][n-1]);
        System.out.println("Inferior izquierda: " + matriz[n-1][0]);
        System.out.println("Inferior derecha: " + matriz[n-1][n-1]);
        scanner.close();
    }
}
