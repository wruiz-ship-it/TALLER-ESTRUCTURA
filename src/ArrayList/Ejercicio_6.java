package src.ArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Ejercicio_6 {
    // Ejercicio 6 - Leer números aleatorios entre -10 y 10 y guardarlos en un ArrayList hasta leer el número 10.
    public static void main(String[] args) {
        Random aleatorio = new Random();
        List<Integer> lista = new ArrayList<>();
        System.out.println("Generando numeros aleatorios entre -10 y 10 hasta obtener 10...");
        while (true) {
            int valor = aleatorio.nextInt(21) - 10;
            lista.add(valor);
            if (valor == 10) break;
        }
        System.out.println("Números leidos: " + lista);
        int sumaNumeros = lista.stream().mapToInt(Integer::intValue).sum();
        double mediaNumeros = lista.isEmpty() ? 0 : (double) sumaNumeros / lista.size();
        System.out.println("Suma de numeros: " + sumaNumeros);
        System.out.println("Media de los numeros: " + mediaNumeros);
    }
}

