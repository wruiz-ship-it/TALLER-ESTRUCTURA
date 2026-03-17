package src.Matrices;

public class Ejercicio_14 {
    // Ejercicio 14 - Inicializar matriz m x n con valores predeterminados y encontrar su transpuesta.
    public static void main(String[] args) {
        int m = 3, n = 4;
        int[][] matriz = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };
        System.out.println("Matriz inicial:");
        imprimir(matriz);
        int[][] transpuesta = new int[n][m];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                transpuesta[j][i] = matriz[i][j];
        System.out.println("Transpuesta de la matriz:");
        imprimir(transpuesta);
    }

    private static void imprimir(int[][] mat) {
        for (int[] fila : mat) {
            for (int k : fila) System.out.print(k + "\t");
            System.out.println();
        }
    }
}

