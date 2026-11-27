import java.util.Scanner;

// EJERCICIO 1
    public static void ejercicio1() {


        System.out.print("Introduce tu nombre: ");
        String nombre = teclado.nextLine();

        System.out.println("Bienvenido " + nombre);
    }

    // EJERCICIO 2
    public static void ejercicio2() {


        System.out.print("Introduce el primer número: ");
        double num1 = teclado.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = teclado.nextDouble();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
    }

    // EJERCICIO 3
    public static void ejercicio3() {


        System.out.print("Introduce un número: ");
        double numero = teclado.nextDouble();

        double raiz = Math.sqrt(numero);

        System.out.println("La raíz cuadrada es: " + raiz);
    }

    // EJERCICIO 4
    public static void ejercicio4() {

        

        System.out.print("Introduce la base: ");
        double base = teclado.nextDouble();

        System.out.print("Introduce el exponente: ");
        double exponente = teclado.nextDouble();

        double potencia = Math.pow(base, exponente);

        System.out.println("La potencia es: " + potencia);
    }

    // EJERCICIO 5
    public static void ejercicio5() {

        

        System.out.print("Introduce el radio del círculo: ");
        double radio = teclado.nextDouble();

        double area = Math.PI * Math.pow(radio, 2);

        System.out.println("El área del círculo es: " + area);
    }

    // EJERCICIO 6
    public static void ejercicio6() {

       

        System.out.print("Introduce el radio de la circunferencia: ");
        double radio = teclado.nextDouble();

        double longitud = 2 * Math.PI * radio;

        System.out.println("La longitud de la circunferencia es: " + longitud);
    }

public class Ejercicios {

    // Scanner para introducir datos por teclado
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        // Activa los ejercicios que quieras ejecutar
        ejercicio1();
        // ejercicio2();
        // ejercicio3();
        // ejercicio4();
        // ejercicio5();
        // ejercicio6();

        teclado.close();
    }

    
}