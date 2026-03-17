package src.Arreglos;

import java.util.Random;

public class Ejercicio_4 {
    // Ejercicio 4 - Leer 25 números enteros aleatorios entre -50 y 50, encontrar menor y mayor.
    public static void main(String[] args) {
        Random aleatorio = new Random();
        int[] arreglo = new int[25];
        for (int i = 0; i < 25; i++) arreglo[i] = aleatorio.nextInt(101) - 50;

        System.out.println("Arreglo de 25 números (-50 hasta 50):");
        for (int v : arreglo) System.out.print(v + " ");
        System.out.println();

        int menor = arreglo[0], mayor = arreglo[0];
        for (int v : arreglo) {
            if (v < menor) menor = v;
            if (v > mayor) mayor = v;
        }
        System.out.println("Numero menor: " + menor);
        System.out.println("Numero mayor: " + mayor);
    }
}

