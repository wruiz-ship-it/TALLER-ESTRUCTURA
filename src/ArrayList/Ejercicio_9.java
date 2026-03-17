package src.ArrayList;

import java.util.*;
import java.util.stream.Collectors;

public class Ejercicio_9 {
    // Ejercicio 9 - Generar ArrayList con 20 números aleatorios entre 1 y 100; ordenar y separar pares/impares.
    public static void main(String[] args) {
        Random aleatorio = new Random();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < 20; i++) lista.add(aleatorio.nextInt(100) + 1);

        System.out.println("Lista original:");
        System.out.println(lista);

        List<Integer> ascendente = new ArrayList<>(lista);
        ascendente.sort(Integer::compareTo);
        System.out.println("Orden de menor a mayor:");
        System.out.println(ascendente);

        List<Integer> descendente = new ArrayList<>(ascendente);
        Collections.reverse(descendente);
        System.out.println("Orden de mayor a menor:");
        System.out.println(descendente);

        List<Integer> pares = ascendente.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
        List<Integer> impares = ascendente.stream().filter(x -> x % 2 != 0).collect(Collectors.toList());
        System.out.println("Numeros pares:");
        System.out.println(pares);
        System.out.println("Numeros impares:");
        System.out.println(impares);
    }
}
