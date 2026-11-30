import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 * arrays_suma_a_s
 */
public class arrays_suma_a_s {

    /*
     * Ejercicio 4: Simulación Iterativa
     * 
     * Crea un array de **150 números aleatorios** comprendidos entre 5 y 10.
     * El programa pedirá por teclado un **número de iteraciones**.
     * Debes recorrer el array y actualizar el valor de cada celda según la
     * siguiente
     * regla: el nuevo valor de una celda será la suma del valor de la celda
     * **anterior**
     * más el valor de la celda **siguiente**.
     * > Realiza una copia del array original, utilizando la función del copia de
     * arrays
     * (clase Arrays).
     ** ¡Cuidado!** La primera y la última celda no se pueden actualizar porque no
     * tienen
     * dos "vecinos". Además, para que los cálculos sean correctos, deberás usar los
     * valores originales del array en cada iteración, no los que ya has modificado.
     */

    public static void arraySuma() {

        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        int[] array1 = new int[150];
        int[] newArray = new int[150];
        boolean pasar = false;
        for (int i = 0; i < array1.length; i++) {
            array1[i] = rd.nextInt(5, 11);

        }
        System.out.println(Arrays.toString(array1));

        System.out.println("Ingresa un numero de iteraciones: ");
        int iteraciones = sc.nextInt();

        if (iteraciones > array1.length) {
            System.out.println("cantidad de iteraciones fuera de rango");
            pasar = false;
        }
        
        if (pasar = true) {
            for (int i = 0; i < iteraciones; i++) {
                if (i == 0) {
                    newArray[i] = array1[i];

                } else if (i > 0 && i < array1.length) {

                    newArray[i] = array1[i - 1] + array1[i + 1];
                } else if (i == array1.length) {
                    newArray[i] = (array1.length - 1);
                }

            }
        }

        System.out.println(Arrays.toString(newArray));

    }

    public static void main(String[] args) {
        arraySuma();
    }

}