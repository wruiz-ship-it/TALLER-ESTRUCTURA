package src.Arreglos;

public class Ejercicio_1 {
    // Ejercicio 1 - Inicializar directamente un arreglo con los primeros 10 números primos e imprimir el arreglo.
    public static void main(String[] args) {
        int[] primos = {2,3,5,7,11,13,17,19,23,29};
        System.out.println("Primeros 10 numeros primos:");
        for (int p : primos) 
        System.out.print(p + " ");
        System.out.println();
    }
}
