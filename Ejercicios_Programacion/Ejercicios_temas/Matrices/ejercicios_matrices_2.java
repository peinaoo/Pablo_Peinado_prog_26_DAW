import java.util.Random;

public class ejercicios_matrices_2 {

    public static int[][] crear_Array_aleatorio (int filas, int columnas){
        Random rd = new Random();


        int [][] array_creado = new int[filas][columnas];

        for (int i = 0; i < array_creado.length; i++) {
            for (int j = 0; j < array_creado[i].length - 1; j++) {
                array_creado[i][j] = rd.nextInt(1,10);
            }
        }

        return array_creado;
    }

    public static int suma_filas (int[][] array1, int fila){

        int suma_fila = 0;
        int acumulador = 0;

        for (int i = fila; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                
                
                j++;
                if ((array1[i][j] - 1) == array1.length - 2 || array1[i][j] == array1.length - 1 ) {
                    break;
                }
                suma_fila = array1[i][j] + array1[i][j + 1];
                acumulador = acumulador + suma_fila;
            }
        }



        return acumulador;
    }

    public static int[][] array_sumado (int [][] matriz){
        

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][matriz[i].length] = suma_filas(matriz, i);
            }
        }

        return matriz;
    }

    

    public static void generar_matriz (int [][]array_generado){

        for (int i = 0; i < array_generado.length; i++) {
            for (int j = 0; j < array_generado[i].length; j++) {

                System.out.print(array_generado[i][j] + " ");
                if (j == array_generado.length - 1) {
                    System.out.println();
                }
            }
        }

    }




    public static void main(String[] args) {
        generar_matriz(array_sumado(crear_Array_aleatorio(4, 5)));
        
    }
}
