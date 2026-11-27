import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

/**
 * ejercicios_matrices_2ETAPA
 */
public class ejercicios_matrices_2ETAPA {

    public static int[][] articulos_cantidad (int filas, int columnas){

        int[][] matriz1 = new int[filas][columnas];
        int[] totalArticulos = new int[filas];
        int totalAcumulado = 0;

        Random rd = new Random();
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                matriz1[i][j] = rd.nextInt(1,201);
            }
        }

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                System.out.print(matriz1[i][j] + "\t");
            }
            System.out.println();
        }

        for (int i = 0; i < matriz1.length; i++) {
            totalAcumulado = 0;
            for (int j = 0; j < matriz1[i].length; j++) {
                totalAcumulado += matriz1[j][i];
            }
            totalArticulos[i] = totalAcumulado;
            System.out.println("La sucursal " + i+1 + " ha vendido " + totalArticulos[i] + " del producto " + i+1);
        }

        return matriz1;
    }


    public static void main(String[] args) {
        articulos_cantidad(5, 5);
    }

}