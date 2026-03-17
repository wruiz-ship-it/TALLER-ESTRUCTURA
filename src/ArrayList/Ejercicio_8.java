package src.ArrayList;

import java.util.*;
import java.util.stream.Collectors;

public class Ejercicio_8 {
    // Ejercicio 8 - Generar ArrayList con 100 números aleatorios entre 1 y 20 y mostrar frecuencias.
    public static void main(String[] args) {
        Random aleatorio = new Random();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < 100; i++) lista.add(aleatorio.nextInt(20) + 1);

        System.out.println("Lista generada 100 números del 1 al20.");
        Map<Integer, Long> frecuencias = lista.stream()
                .collect(Collectors.groupingBy(i -> i, TreeMap::new, Collectors.counting()));

        System.out.println("Número : Frecuencia");
        int numeroMasRepite = -1;
        long frecuenciaMaxima = -1;
        for (Map.Entry<Integer, Long> entrada : frecuencias.entrySet()) {
            System.out.println(entrada.getKey() + " : " + entrada.getValue());
            if (entrada.getValue() > frecuenciaMaxima) {
                frecuenciaMaxima = entrada.getValue();
                numeroMasRepite = entrada.getKey();
            }
        }
        System.out.println("Número que más se repite: " + numeroMasRepite + " (veces: " + frecuenciaMaxima + ")");
    }
}

