package src.Arreglos;

import java.math.BigInteger;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio_3 {
    // Ejercicio 3 - Leer n números enteros aleatorios, almacenarlos en un arreglo y calcular el factorial de cada número.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random aleatorio = new Random();
        System.out.print("Ingrese n (cantidad de números aleatorios): ");
        int n = scanner.nextInt();
        int[] numeros = new int[n];
        BigInteger[] factoriales = new BigInteger[n];

        for (int i = 0; i < n; i++) {
            numeros[i] = aleatorio.nextInt(16); 
            factoriales[i] = factorial(numeros[i]);
        }

        System.out.println("Números generados:");
        for (int v : numeros) System.out.print(v + " ");
        System.out.println("\nFactoriales:");
        for (BigInteger f : factoriales) System.out.print(f + " ");
        System.out.println();
        scanner.close();
    }

    private static BigInteger factorial(int x) {
        if (x < 0) return BigInteger.ZERO;
        BigInteger resultado = BigInteger.ONE;
        for (int i = 2; i <= x; i++) resultado = resultado.multiply(BigInteger.valueOf(i));
        return resultado;
    }
}

