package src.Arreglos;

import java.util.Random;

public class Ejercicio_5 {
    // Ejercicio 5 - Inicializa un arreglo con 20 números aleatorios, invertir cada número y guardar en otro arreglo.
    public static void main(String[] args) {
        Random aleatorio = new Random();
        int[] originales = new int[20];
        int[] invertidos = new int[20];

        for (int i = 0; i < 20; i++) {
            originales[i] = aleatorio.nextInt(1000) - 500; 
            invertidos[i] = invertirNumero(originales[i]);
        }

        System.out.println("Numeros Originales:");
        for (int j : originales) System.out.print(j + " ");
        System.out.println("\n NumerosInvertidos:");
        for (int j : invertidos) System.out.print(j + " ");
        System.out.println();
    }

    private static int invertirNumero(int x) {
        boolean negativo = x < 0;
        int valor = Math.abs(x);
        int invertido = 0;
        while (valor > 0) {
            invertido = invertido * 10 + (valor % 10);
            valor /= 10;
        }
        return negativo ? -invertido : invertido;
    }
}

