import java.util.Scanner;

public class App {
public static Scanner teclado1 = new Scanner(System.in);
// EJERCICIO 1
    public static void ejercicio1() {


        System.out.print("Introduce tu nombre: ");
        String nombre = teclado1.nextLine();

        System.out.println("Bienvenido " + nombre);
    }

    // EJERCICIO 2
    public static void ejercicio2() {


        System.out.print("Introduce el primer número: ");
        double num1 = teclado1.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = teclado1.nextDouble();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
    }

    // EJERCICIO 3
    public static void ejercicio3() {


        System.out.print("Introduce un número: ");
        double numero = teclado1.nextDouble();

        double raiz = Math.sqrt(numero);

        System.out.println("La raíz cuadrada es: " + raiz);
    }

    // EJERCICIO 4
    public static void ejercicio4() {

        

        System.out.print("Introduce la base: ");
        double base = teclado1.nextDouble();

        System.out.print("Introduce el exponente: ");
        double exponente = teclado1.nextDouble();

        double potencia = Math.pow(base, exponente);

        System.out.println("La potencia es: " + potencia);
    }

    // EJERCICIO 5
    public void ejercicio5() {

        

        System.out.print("Introduce el radio del círculo: ");
        double radio = teclado1.nextDouble();

        double area = Math.PI * Math.pow(radio, 2);

        System.out.println("El área del círculo es: " + area);
    }

     // EJERCICIO 6
    public static void ejercicio6() {

        System.out.println("EJERCICIO 6");

        System.out.print("Introduce el radio de la circunferencia: ");
        double radio = teclado1.nextDouble();

        double longitud = 2 * Math.PI * radio;

        System.out.println("La longitud de la circunferencia es: " + longitud);
    }

     // EJERCICIO 7
    public static void ejercicio7() {

        String contraseña = "Noura2020";
        System.out.println("Introduzca su contraseña");
        String respuesta = teclado1.nextLine();
        if (respuesta.equals(contraseña)) {
            System.out.println("Accediendo...");
        }
        else{
            System.out.println("Su contraseña no es la correcta");
        }
    }

     public static void ejercicio8() {

    System.out.print("Introduce una frase: ");
    String frase = teclado1.nextLine();
    int alcance = frase.length();
    char primera_letra = frase.charAt(0);
    char ultima_letra = frase.charAt(alcance - 1);



    System.out.println("la frase tiene " + frase.length() + "espacios");
    System.out.println("La primera letra es: " + primera_letra + ", la ultima letra es: " + ultima_letra);
}

   public static void ejercicio9() {

    System.out.print("Introduce una frase que contenga la palabra amigo: ");
    String frase = teclado1.nextLine();

    int posicion = frase.indexOf("amigo");

    String palabra = frase.substring(posicion, posicion + 5);

    System.out.println("La palabra encontrada es: " + palabra + ", se encuentra en la posicion " + posicion);
}
    



   
   

    public static void main(String[] args) {
        //App app = new App();
        //app.ejercicio5();
        // Activa los ejercicios que quieras ejecutar
        // ejercicio1();
        // ejercicio2();
        // ejercicio3();
        // ejercicio4();
        // ejercicio5();
        // ejercicio6();
        // ejercicio7();
        ejercicio9();

        
    }

    
}