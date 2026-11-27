import java.util.Random;

public class ejercicios_matrices {

    public static void ejercicio_15() {

        int[][] matriz_1 = new int[5][5];
        int contador_unos = 0;
        Random rd = new Random();

        for (int i = 0; i < matriz_1.length; i++) {
            for (int j = 0; j < matriz_1[i].length; j++) {
                matriz_1[i][j] = 0;
            }
        }

        while (contador_unos < 10) {

            int i = rd.nextInt(5);
            int j = rd.nextInt(5);

            // Comprobamos que la casilla esté vacía
            if (matriz_1[i][j] == 0) {

                // Comprobamos que no tenga unos contiguos
                // vertical u horizontalmente

                boolean valido = true;

                if (i > 0 && matriz_1[i - 1][j] == 1) {
                    valido = false;
                }

                if (i < matriz_1.length - 1 && matriz_1[i + 1][j] == 1) {
                    valido = false;
                }

                if (j > 0 && matriz_1[i][j - 1] == 1) {
                    valido = false;
                }

                if (j < matriz_1[i].length - 1 && matriz_1[i][j + 1] == 1) {
                    valido = false;
                }

                // Si cumple las condiciones, colocamos el 1
                if (valido) {
                    matriz_1[i][j] = 1;
                    contador_unos++;
                }
            }
        }

        // Mostramos la matriz
        for (int i = 0; i < matriz_1.length; i++) {
            for (int j = 0; j < matriz_1[i].length; j++) {
                System.out.print(matriz_1[i][j] + "\t");
            }
            System.out.println();
            System.out.println();
            System.out.println();


        }
    }

    public static void main(String[] args) {
        ejercicio_15();
    }

}