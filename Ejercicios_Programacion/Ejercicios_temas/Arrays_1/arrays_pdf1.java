
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class arrays_pdf1 {

    public static void ejercicio10() {
        int[][] cuadricula = new int[3][3];
        int contador_unos = 0;
        for (int i = 0; i < cuadricula.length; i++) {

            for (int j = 0; j < cuadricula.length; j++) {
                if (contador_unos < 3) {
                    Random rd = new Random();
                    cuadricula[i][j] = rd.nextInt(0, 2);
                    if (cuadricula[i][j] == 1) {
                        contador_unos++;
                    }
                } 
                else{
                    cuadricula[i][j] = 0;
                }


                System.out.print(cuadricula[i][j] + " ");
                if (j == 2) {
                    System.out.println();
                }
            }

        }

    }

    public static void main(String[] args) {

        ejercicio10();

    }

}
