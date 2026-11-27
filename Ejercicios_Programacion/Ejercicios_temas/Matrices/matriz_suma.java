import java.util.Random;

public class matriz_suma {

    public static void mostrarMatriz(int[][] matriz_mostrar) {

        for (int i = 0; i < matriz_mostrar.length; i++) {
            for (int j = 0; j < matriz_mostrar[i].length; j++) {
                System.out.print(matriz_mostrar[i][j] + "\t");
                if (j == matriz_mostrar[i].length - 1) {
                    System.out.println();
                    System.out.println();
                    System.out.println();
                }
            }
        }

    }

    public static int[][] generar_Matriz_aleatoria(int filas, int columnas) {
        Random rd = new Random();
        int[][] matriz1 = new int[filas][columnas];
        for (int i = 0; i < matriz1.length - 1; i++) {
            for (int j = 0; j < matriz1[i].length - 1; j++) {
                matriz1[i][j] = rd.nextInt(1, 10);
            }
        }

        mostrarMatriz(matriz1);
        return matriz1;

    }

    public static int sumafilas(int[][] matriz_sumar, int fila) {

        int suma_fila_n = 0;

        if (fila < matriz_sumar.length && fila >= 0) {
            for (int i = fila; i <= fila; i++) {
                for (int j = 0; j < matriz_sumar[i].length - 1; j++) {
                    suma_fila_n = suma_fila_n + matriz_sumar[i][j];
                }
            }
        }

        return suma_fila_n;

    }

    public static int sumaColumnas(int[][] matriz_sumar, int columna) {

        int suma_columna_n = 0;

        if (columna < matriz_sumar.length && columna >= 0) {
            for (int i = columna; i <= columna; i++) {
                for (int j = 0; j < matriz_sumar[i].length - 1; j++) {
                    suma_columna_n = suma_columna_n + matriz_sumar[j][i];
                }
            }
        }

        return suma_columna_n;

    }

    public static int[][] matriz_sumada(int[][] matriz_nueva) {

        int suma_fila_n = 0;

        for (int i = 0; i < matriz_nueva.length; i++) {
            matriz_nueva[matriz_nueva.length - 1][i] = sumaColumnas(matriz_nueva, i);

        }
        for (int i = 0; i < matriz_nueva.length; i++) {
            for (int j = 0; j < matriz_nueva[i].length; j++) {
                matriz_nueva[i][matriz_nueva[i].length - 1] = sumafilas(matriz_nueva, i);
            }
        }
        mostrarMatriz(matriz_nueva);
        return matriz_nueva;

    }

    public static void main(String[] args) {
        int[][] m = generar_Matriz_aleatoria(6, 7);
        System.out.println("---------------------------");
        System.out.println();
        matriz_sumada(m);
    }
}