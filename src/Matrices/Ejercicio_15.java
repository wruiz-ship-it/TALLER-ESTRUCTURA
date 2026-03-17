package src.Matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio_15 {
    // Ejercicio 15 - Inicializar matriz m x n (m y n por teclado), rellenar con aleatorios e intercambiar primera y segunda fila.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.print("Ejercicio 15 - Filas m: ");
        int m = scanner.nextInt();
        System.out.print("Columnas n: ");
        int n = scanner.nextInt();
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                matriz[i][j] = aleatorio.nextInt(100);

        System.out.println("Matriz original:");
        imprimir(matriz);

        if (m >= 2) {
            int[] temporal = matriz[0];
            matriz[0] = matriz[1];
            matriz[1] = temporal;
            System.out.println("Después de intercambiar fila 0 y 1:");
            imprimir(matriz);
        } else {
            System.out.println("No hay segunda fila para intercambiar.");
        }
        scanner.close();
    }

    private static void imprimir(int[][] mat) {
        for (int[] fila : mat) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }
    }
}
