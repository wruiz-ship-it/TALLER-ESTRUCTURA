package src.Matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio_12 {
    // Ejercicio 12 - Inicializar matriz n x n con aleatorios entre -50 y 50 y sumar diagonal opuesta.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.print("Tamaño n matriz n x n: ");
        int n = scanner.nextInt();
        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matriz[i][j] = aleatorio.nextInt(101) - 50;

        int suma = 0;
        for (int i = 0; i < n; i++) suma += matriz[i][n - 1 - i];
        System.out.println("Sumatoria diagonal opuesta: " + suma);
        scanner.close();
    }
}

