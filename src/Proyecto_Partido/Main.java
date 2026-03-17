package src.Proyecto_Partido;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static final String ficheroPartido =
            "C:\\Users\\ESTUDIANTE\\Documents\\NetBeansProjects\\ProyectoPartido\\src\\proyectopartido\\PartidoLiga.txt";

    public static void main(String[] args) {
        System.out.println("---Se crea una arraylist para trabajar en el main---");
        List<ProyectoPartido> partidos = leerFicheroPartidos(ficheroPartido);

        System.out.println("...Guardado\nTOTAL DE PARTIDOS: " + partidos.size());

        System.out.println("\n--- Lista completa de partidos (índice : partido) ---");
        imprimirPartidosConIndice(partidos);

        System.out.println("\n--- Partidos donde el visitante fue el ganador ---");
        mostrarVisitanteGanador(partidos);

        System.out.println("\n--- Veces que ganó Barcelona ---");
        long victoriasBarcelona = contarVictoriasEquipo(partidos, "Barcelona");
        System.out.println("Barcelona ganó: " + victoriasBarcelona + " veces.");

        System.out.println("\n--- Eliminar partidos cuyo resultado no sea empate (se modifica la lista 'partidos') ---");
        eliminarNoEmpates(partidos);
        System.out.println("Lista después de eliminar no empates (solo empates quedan):");
        if (partidos.isEmpty()) {
            System.out.println("No quedan partidos (no hay empates).");
        } else {
            imprimirPartidosConIndice(partidos);
        }

        System.out.println("\n--- Contar cuántos partidos ganó el equipo local (en la muestra original) ---");
        List<ProyectoPartido> muestraOriginal = leerFicheroPartidos(ficheroPartido);
        long victoriasLocal = contarVictoriasLocal(muestraOriginal);
        System.out.println("Partidos ganados por el equipo local (muestra original): " + victoriasLocal);

        // Opción interactiva: eliminar un partido por índice de la lista original cargada al inicio
        Scanner scanner = new Scanner(System.in);
        System.out.print("\n¿Desea eliminar un partido por índice de la lista original cargada al inicio? (s/n): ");
        String respuesta = scanner.next();
        if (respuesta.equalsIgnoreCase("s")) {
            if (muestraOriginal.isEmpty()) {
                System.out.println("No hay lista original disponible para eliminar.");
            } else {
                System.out.println("Lista original:");
                imprimirPartidosConIndice(muestraOriginal);
                System.out.print("Ingrese índice (0.." + (muestraOriginal.size() - 1) + "): ");
                if (scanner.hasNextInt()) {
                    int indice = scanner.nextInt();
                    if (indice >= 0 && indice < muestraOriginal.size()) {
                        ProyectoPartido eliminado = muestraOriginal.remove(indice);
                        System.out.println("Partido eliminado: " + eliminado);
                        System.out.println("Lista original actualizada:");
                        imprimirPartidosConIndice(muestraOriginal);
                    } else {
                        System.out.println("Índice fuera de rango.");
                    }
                } else {
                    System.out.println("Entrada inválida.");
                }
            }
        }

        scanner.close();
        System.out.println("\n--- Fin del programa ---");
    }

    
    
    private static List<ProyectoPartido> leerFicheroPartidos(String rutaFichero) {
        List<ProyectoPartido> lista = new ArrayList<>();
        File fichero = new File(rutaFichero);
        Scanner leerLinea = null;
        try {
            leerLinea = new Scanner(fichero);
            while (leerLinea.hasNextLine()) {
                String linea = leerLinea.nextLine().trim();
                if (linea.isEmpty()) continue;
                String[] partes = linea.split("::");
                // Validar que tenga al menos 4 partes
                if (partes.length < 4) continue;
                ProyectoPartido partido = new ProyectoPartido();
                partido.setEquipoLocal(partes[0].trim());
                partido.setEquipoVisitante(partes[1].trim());
                try {
                    partido.setGoLocal(Integer.parseInt(partes[2].trim()));
                    partido.setGolVisitante(Integer.parseInt(partes[3].trim()));
                } catch (NumberFormatException nfe) {
                    // Si no se puede parsear, saltar la línea
                    continue;
                }
                lista.add(partido);
            }
        } catch (Exception e) {
            System.out.println("Archivo no leído o no encontrado: " + rutaFichero);
        } finally {
            if (leerLinea != null) leerLinea.close();
        }
        return lista;
    }

    private static void imprimirPartidosConIndice(List<ProyectoPartido> partidos) {
        for (int i = 0; i < partidos.size(); i++) {
            System.out.println(i + ": " + partidos.get(i));
        }
    }

    private static void mostrarVisitanteGanador(List<ProyectoPartido> partidos) {
        boolean alguno = false;
        for (ProyectoPartido p : partidos) {
            if (p.getGolVisitante() > p.getGoLocal()) {
                System.out.println(p);
                alguno = true;
            }
        }
        if (!alguno) System.out.println("No hay partidos donde el visitante haya ganado.");
    }

    private static long contarVictoriasEquipo(List<ProyectoPartido> partidos, String nombreEquipo) {
        long contador = 0;
        for (ProyectoPartido p : partidos) {
            boolean localGana = p.getEquipoLocal().equalsIgnoreCase(nombreEquipo) && p.getGoLocal() > p.getGolVisitante();
            boolean visitanteGana = p.getEquipoVisitante().equalsIgnoreCase(nombreEquipo) && p.getGolVisitante() > p.getGoLocal();
            if (localGana || visitanteGana) contador++;
        }
        return contador;
    }

    private static void eliminarNoEmpates(List<ProyectoPartido> partidos) {
        Iterator<ProyectoPartido> iter = partidos.iterator();
        while (iter.hasNext()) {
            ProyectoPartido p = iter.next();
            if (p.getGoLocal() != p.getGolVisitante()) {
                iter.remove();
            }
        }
    }

    private static long contarVictoriasLocal(List<ProyectoPartido> partidos) {
        long contador = 0;
        for (ProyectoPartido p : partidos) {
            if (p.getGoLocal() > p.getGolVisitante()) contador++;
        }
        return contador;
    }
}

