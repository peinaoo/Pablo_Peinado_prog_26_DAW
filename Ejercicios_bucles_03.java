import java.util.Scanner;
import java.util.Arrays;

public class Ejercicios_bucles_03 {

    public static Scanner teclado = new Scanner(System.in);
    /*Ejercicio 5: Crea un programa que pida al usuario un número entero positivo y calcule la suma de
    todos los números primos hasta ese número.
    ejercicio*/

    public static int calcularNumeroPrimo (int numero_introducido){

        int suma_primos = 0;
    
        for (int i = 2; i < numero_introducido; i++) {

            int resultado_divisores = numero_introducido%i;
            if (resultado_divisores == 0) {
                
                for (int j = 1; j < i; j++) {

                    int resultado_divisores_divisor = i%j;
                    if (resultado_divisores_divisor == 2) {
                        suma_primos = suma_primos + i;
                    }
                    
                }
                
            }   
            
        }
        return suma_primos;
        
    }


    public static void ejercicio_05(){

        int respuesta_numero = 0;
        boolean respuesta_es_valida = false;

        do {
            System.out.println("Introduce un numero entero: ");
            if (teclado.hasNextInt()) {
                respuesta_numero = teclado.nextInt();
                respuesta_es_valida = true;
            }
            else{
                System.out.println("El numero introducido no es válido");
            }
        } while (respuesta_es_valida = false);
        
        
        System.out.println("La suma de los numeros primos es: " +  calcularNumeroPrimo(respuesta_numero));

        
    }

    public static void arrayBidimensional (){

        int[][] numeros = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.print(numeros[i][j] + " ");
            }
            System.out.println();
        }
    }

        public static void sumaPorElementoM (int numero1, int numero2, int numero3, int enteroporarray){

        int[] array1 = {numero1, numero2 ,numero3};
        
        System.out.printf("El array consta de: %d, %d, %d ", array1[0], array1[1], array1[2] );
        
        for (int i = 0; i <= array1.length - 1; i++) {
            array1[i] = array1[i] + enteroporarray; 
        }
        System.out.println();
        System.out.printf("El array ha cambiado a: %d, %d, %d ", array1[0], array1[1], array1[2]);

        
        
    }

    public static void negacionBooleana (boolean cuestion1, boolean cuestion2, boolean cuestion3, boolean cuestion4){

        boolean[] array_booleanos = {cuestion1, cuestion2 ,cuestion3, cuestion4};
        boolean[] array_booleanos_invertido = {false, false, false, false};
            
        System.out.println(java.util.Arrays.toString(array_booleanos));

        for (int i = 0; i <= array_booleanos.length - 1; i++) {
                
            array_booleanos_invertido[i]  = !array_booleanos[i];
             
        }

        System.out.println(java.util.Arrays.toString(array_booleanos_invertido));

        
        
    }

    public static void tablero10x10 (){
        
        
        char[][] tablero = new char[10][10];
        char[] letras = {'A','B','C','D','E','F','G','H','I','J'};
        int[] numeros = {0,1,2,3,4,5,6,7,8,9};
        char barra = '-';
        
            
        System.out.print("    ");
            for (int i = 0; i < numeros.length; i++) {
                    System.out.print(numeros[i] + "   ");
                    }  
            
            System.out.println();
            System.out.println();

        for (int i = 0; i <= tablero.length - 1; i++) {
            for (int j = 0; j < tablero.length; j++) {
                    tablero[i][j] = barra;
                    
            }
                
        }   

            for (int i = 0; i < tablero.length; i++) {
               System.out.print(letras[i] + "   ");

                    for (int j = 0; j < tablero.length; j++) {
                        System.out.print(tablero[i][j] + "   ");
                    }
                System.out.println();
                System.out.println();
                
            }
        
          
        
    }


    public static void main(String[] args) {
        tablero10x10();
    }
}
