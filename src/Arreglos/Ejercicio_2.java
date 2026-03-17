package src.Arreglos;

public class Ejercicio_2 {
    // Ejercicio 2 - Inicializar por programa un arreglo con los 100 primeros números pares e imprimirlo.
    public static void main(String[] args) {
        int[] numerosPares = new int[100];
        for (int i = 0; i < 100; i++) numerosPares[i] = 2 * (i + 1);

        System.out.println("imprimiendo primeros numeros pares en una linea:");
        for (int v : numerosPares) System.out.print(v + " ");
        System.out.println("\n");

        System.out.println("imprimiendo los 100 primeros pares en 10 líneas:");
        for (int linea = 0; linea < 10; linea++) {
            System.out.print("Línea " + (linea + 1) + ": ");
            for (int j = 0; j < 10; j++) {
                System.out.print(numerosPares[linea * 10 + j] + (j < 9 ? " " : ""));
            }
            System.out.println();
        }
    }
}
