package src.Matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio_11 {
    // Ejercicio 11 - Inicializar matriz m x n con aleatorios y buscar un entero (primera ocurrencia).
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.print("Ejercicio 11 - Filas m: ");
        int m = scanner.nextInt();
        System.out.print("Columnas n: ");
        int n = scanner.nextInt();
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                matriz[i][j] = aleatorio.nextInt(100);

        System.out.print("Número a buscar: ");
        int objetivo = scanner.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < m && !encontrado; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] == objetivo) {
                    System.out.println("Encontrado en posición: fila " + i + " columna " + j);
                    encontrado = true;
                    break;
                }
            }
        }
        if (!encontrado) System.out.println("No se encontró el número.");
        scanner.close();
    }
}
