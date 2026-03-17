package src.ArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio_7 {
    // Ejercicio 7 - Inicializar ArrayList con 20 primeros pares, insertar en orden y borrar un valor solicitado.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();
        for (int i = 1; i <= 20; i++) lista.add(2 * i);

        System.out.println("Lista inicial:");
        System.out.println(lista);

        System.out.print("Ingrese un número para insertar en la posición correcta: ");
        int valorInsertar = scanner.nextInt();
        int posicion = 0;
        while (posicion < lista.size() && lista.get(posicion) < valorInsertar) posicion++;
        lista.add(posicion, valorInsertar);
        System.out.println("Lista después de insertar:");
        System.out.println(lista);

        System.out.print("Ingrese un valor a borrar (si es queexiste): ");
        int valorBorrar = scanner.nextInt();
        boolean eliminado = lista.remove((Integer) valorBorrar);
        System.out.println("¿Removido? " + eliminado);
        System.out.println("Lista final:");
        System.out.println(lista);
        scanner.close();
    }
}

