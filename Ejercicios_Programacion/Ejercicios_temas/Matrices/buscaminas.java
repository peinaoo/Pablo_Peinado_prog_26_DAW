import java.util.Random;
import java.util.Scanner;

public class buscaminas {

    public static int comprobarPeligrosidad(String[][] matriz1, int fila, int columna) {

        int peligrosidad = 0;

        // CENTRO
        if (fila > 0 && columna > 0 && fila < matriz1.length - 1 && columna < matriz1[fila].length - 1) {

            if (matriz1[fila - 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // BORDE IZQUIERDO
        else if (fila > 0 && fila < matriz1.length - 1 && columna == 0) {

            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // BORDE SUPERIOR
        else if (fila == 0 && columna > 0 && columna < matriz1[fila].length - 1) {

            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // BORDE DERECHO
        else if (fila > 0 && fila < matriz1.length - 1 && columna == matriz1[fila].length - 1) {

            if (matriz1[fila - 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
        }

        // BORDE INFERIOR
        else if (fila == matriz1.length - 1 && columna > 0 && columna < matriz1[fila].length - 1) {

            if (matriz1[fila - 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // ESQUINA SUPERIOR IZQUIERDA
        else if (fila == 0 && columna == 0) {

            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // ESQUINA INFERIOR IZQUIERDA
        else if (fila == matriz1.length - 1 && columna == 0) {

            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna + 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna + 1].equals("*")) {
                peligrosidad++;
            }
        }

        // ESQUINA SUPERIOR DERECHA
        else if (fila == 0 && columna == matriz1[fila].length - 1) {

            if (matriz1[fila + 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila + 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
        }

        // ESQUINA INFERIOR DERECHA
        else if (fila == matriz1.length - 1 && columna == matriz1[fila].length - 1) {

            if (matriz1[fila - 1][columna].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila][columna - 1].equals("*")) {
                peligrosidad++;
            }
            if (matriz1[fila - 1][columna - 1].equals("*")) {
                peligrosidad++;
            }
        }

        return peligrosidad;
    }

    public static void buscaminas() throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int gatoSch = 0;
        int contadorBombas = 0;

        String[][] matriz = new String[8][8];

        while (contadorBombas != 10) {

            contadorBombas = 0;

            // Limpiar matriz en cada intento
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    matriz[i][j] = ".";
                }
            }

            // Generar matriz
            for (int i = 0; i < 10; i++) {

                matriz[rd.nextInt(0, 8)][rd.nextInt(0, 8)] = "*";

            }
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {

                    if (matriz[i][j].equals("*")) {
                        contadorBombas++;

                    }

                }
            }
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print(matriz[i][j] + "\t");

                }
                System.out.println();
                System.out.println();

            }
            System.out.println(
                    "-----------------------------------------------------------------------------------------------------------------------");
            System.out.println();

        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] != "*") {

                    matriz[i][j] = Integer.toString(comprobarPeligrosidad(matriz, i, j));
                }

            }
        }

        // Mostrar matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
            System.out.println();
            System.out.println();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        buscaminas();
    }
}
