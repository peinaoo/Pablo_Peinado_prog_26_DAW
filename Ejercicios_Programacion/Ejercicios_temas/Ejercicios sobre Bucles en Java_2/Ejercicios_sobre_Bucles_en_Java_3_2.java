/**
 * Ejercicios sobre Bucles en Java_3_2
 */
import java.util.Scanner;
import java.util.Random;
public class Ejercicios_sobre_Bucles_en_Java_3_2 {




    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
        ejercicio7();
        ejercicio8();
        ejercicio9();
    }


    // EJERCICIO 1
    public static void ejercicio1() {

        System.out.println("EJERCICIO 1");

        // WHILE
        int i = 1;

        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        // DO WHILE
        i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        // FOR
        for (i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }


    // EJERCICIO 2
    public static void ejercicio2() {

        System.out.println("EJERCICIO 2");

        int numero;

        do {
            System.out.print("Introduce un número entre 1 y 10: ");
            numero = sc.nextInt();

        } while (numero < 1 || numero > 10);

        System.out.println("Número correcto: " + numero);
    }


    // EJERCICIO 3
    public static void ejercicio3() {

        System.out.println("EJERCICIO 3");

        int suma = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Introduce el número " + i + ": ");
            int numero = sc.nextInt();

            suma = suma + numero;
        }

        double media = suma / 10.0;

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
    }


    // EJERCICIO 4
    public static void ejercicio4() {

        System.out.println("EJERCICIO 4");

        String nombreCorrecto = "Carlos";
        String nombre;

        do {

            System.out.print("Adivina el nombre: ");
            nombre = sc.next();

        } while (!nombre.equalsIgnoreCase(nombreCorrecto));

        System.out.println("¡Correcto!");
    }


    // EJERCICIO 5
    public static void ejercicio5() {

        System.out.println("EJERCICIO 5");

        String respuesta;

        do {

            int dado1 = random.nextInt(6) + 1;
            int dado2 = random.nextInt(6) + 1;

            System.out.println("Dado 1: " + dado1);
            System.out.println("Dado 2: " + dado2);

            System.out.print("¿Quieres volver a tirar? (s/n): ");
            respuesta = sc.next();

        } while (respuesta.equalsIgnoreCase("s"));
    }


    // EJERCICIO 6
    public static void ejercicio6() {

        System.out.println("EJERCICIO 6");

        int secreto = 50;
        int intento;

        do {

            System.out.print("Adivina el número: ");
            intento = sc.nextInt();

            if (intento < secreto) {

                System.out.println("El número es mayor.");

            } else if (intento > secreto) {

                System.out.println("El número es menor.");
            }

        } while (intento != secreto);

        System.out.println("¡Has acertado!");
    }


    // EJERCICIO 7
    public static void ejercicio7() {

        System.out.println("EJERCICIO 7");

        System.out.print("Introduce la hora: ");
        int hora = sc.nextInt();

        System.out.print("Introduce los minutos: ");
        int minutos = sc.nextInt();

        int segundos = 0;

        while (true) {

            System.out.printf("%02d:%02d:%02d%n",
                    hora, minutos, segundos);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error en el reloj.");
            }

            segundos++;

            if (segundos == 60) {
                segundos = 0;
                minutos++;
            }

            if (minutos == 60) {
                minutos = 0;
                hora++;
            }

            if (hora == 24) {
                hora = 0;
            }
        }
    }


    // EJERCICIO 8
    public static void ejercicio8() {

        System.out.println("EJERCICIO 8");

        System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        int factorial = 1;

        for (int i = 1; i <= numero; i++) {

            factorial = factorial * i;
        }

        System.out.println("El factorial es: " + factorial);
    }


    // EJERCICIO 9
    public static void ejercicio9() {

        System.out.println("EJERCICIO 9");

        System.out.print("Introduce el número de filas: ");
        int filas = sc.nextInt();

        // Escalera normal
        for (int i = 1; i <= filas; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print("*");
            }

            System.out.println();
        }

        // Pirámide invertida
        for (int i = filas; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {

                System.out.print("*");
            }

            System.out.println();
        }
    
}


    
