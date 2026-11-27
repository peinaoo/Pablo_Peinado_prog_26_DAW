import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ejercicios_matrices_3ETAPA {
    public static Scanner sc = new Scanner(System.in);
    /*
     * Ejercicio 2: Filtrando por el Último Dígito
     * Crea un programa que haga lo siguiente:
     * 1. Pide al usuario un tamaño para un array de números.
     * 2. Rellena el array con números aleatorios entre 1 y 300.
     * 3. Pide al usuario que introduzca un **dígito** (de 0 a 9).
     * 4. Busca en el array todos los números que **acaben en ese dígito** y
     * guárdalos en
     * un nuevo array.
     * 5. Finalmente, muestra el array con los números encontrados.
     * Por ejemplo, si el usuario elige el dígito `5`, el programa podría encontrar
     * números como `25`, `155`, `85`, etc
     */

    public static int pedir_n_elementos() {
        boolean bandera = false;
        int dimension_n = -1;
        do {
            System.out.println("Introduce dimension de array: ");
            dimension_n = sc.nextInt();

            if (dimension_n > 0) {
                bandera = true;
            } else {
                System.out.println("Introduce un numero correcto");

            }

        } while (!bandera);

        return dimension_n;
    }

    public static int pedir_n_Usuario() {

        boolean bandera = false;
        int elemento_n = -1;
        do {

            System.out.println("Introduce un valor del 0 al 9");
            System.out.println("Introduce s para salir");
            elemento_n = sc.nextInt();
            if (elemento_n >= -1 && elemento_n <= 9) {

                bandera = true;

            } else {
                System.out.println("El numero introducido no es correcto ");
            }

        } while (bandera == false);
        return elemento_n;

    }

    public static int[] arrayDigitos() {
        int elementos = pedir_n_elementos();
        int[] array1 = new int[elementos];
        Random rd = new Random();
        for (int i = 0; i < array1.length; i++) {

            array1[i] = rd.nextInt(1, 301);

        }
        return array1;
    }

    public static int[] generar_array_lastdigit(int[] array_introducir) {

        System.out.println(Arrays.toString(array_introducir));

        int[] nuevo_Array = new int[0];
        boolean bandera = false;
        int posicion = 0;
        int valor = -5;

        valor = pedir_n_Usuario();
        for (int i = 0; i < array_introducir.length; i++) {

            if (array_introducir[i] % 10 == valor) {
                nuevo_Array = Arrays.copyOf(nuevo_Array, nuevo_Array.length + 1);
                nuevo_Array[posicion] = array_introducir[i];
                posicion++;
            }
            bandera = true;
        }

        System.out.println(Arrays.toString(nuevo_Array));

        return array_introducir;
    }

    public static void quiniela() {
        String[][] equipos = new String[15][2];
        int[][] resultados = new int[15][2];
        String[] nombres_equipos = { "A", "B", "C", "D", "E" };
        int random = 0;
        Random rd = new Random();
        for (int i = 0; i < equipos.length; i++) {
            for (int j = 0; j < equipos[i].length; j++) {
                switch (random = rd.nextInt(0, 5)) {
                    case 0:
                        equipos[i][j] = nombres_equipos[random];
                        while (j == 1 && equipos[i][j - 1] == equipos[i][j]) {
                            equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];
                        }
                        break;
                    case 1:
                        equipos[i][j] = nombres_equipos[random];
                        while (j == 1 && equipos[i][j - 1] == equipos[i][j]) {
                            equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];
                        }
                        break;
                    case 2:
                        equipos[i][j] = nombres_equipos[random];
                        while (j == 1 && equipos[i][j - 1] == equipos[i][j]) {
                            equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];
                        }
                        break;
                    case 3:
                        equipos[i][j] = nombres_equipos[random];
                        while (j == 1 && equipos[i][j - 1] == equipos[i][j]) {
                            equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];
                        }
                        break;
                    case 4:
                        equipos[i][j] = nombres_equipos[random];
                        while (j == 1 && equipos[i][j - 1] == equipos[i][j]) {
                            equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];
                        }
                        break;

                    default:
                        break;
                }
            }

        }
        for (int i = 0; i < resultados.length; i++) {
            for (int j = 0; j < resultados[i].length; j++) {
                switch (random = rd.nextInt(0, 5)) {
                    case 0:
                        resultados[i][j] = random;
                        equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];

                        break;
                    case 1:
                        resultados[i][j] = random;
                        equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];

                        break;
                    case 2:
                        resultados[i][j] = random;
                        equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];

                        break;
                    case 3:
                        resultados[i][j] = random;
                        equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];

                        break;
                    case 4:
                        resultados[i][j] = random;
                        equipos[i][j] = nombres_equipos[rd.nextInt(0, 5)];

                        break;

                    default:
                        break;
                }
            }

        }
        for (int i = 0; i < equipos.length; i++) {
            for (int j = 0; j < equipos[i].length; j++) {
                System.out.print(equipos[i][j] + "\t" + "\t");
            }
            System.out.println();
            System.out.println();
        }

    }

    public static void main(String[] args) {

        int[] array = arrayDigitos();
        generar_array_lastdigit(array);
    }
}
