
import java.util.Scanner;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
public class Actividad_4   {
    
static int numero_comprobación_clase;
    



            
        

/**
 * Actividad 3
 */


    public static Scanner input = new Scanner(System.in);

    // Escribe un programa que pida un número y diga si es o no múltiplo de 3
    public static void Ejercicio1() {

        int numero;

        System.out.println("Introduce un número: ");
        numero = input.nextInt();

        if (numero % 3 == 0) {
            System.out.println("El número es múltiplo de 3");
        }
        else {
            System.out.println("El número no es múltiplo de 3");
        }
    }


    // Escribe un programa que lee por teclado tres números enteros y calcula y muestra el mayor de los tres
    public static void Ejercicio2() {

        int numero_1;
        int numero_2;
        int numero_3;

        System.out.println("Introduce el primer número: ");
        numero_1 = input.nextInt();

        System.out.println("Introduce el segundo número: ");
        numero_2 = input.nextInt();

        System.out.println("Introduce el tercer número: ");
        numero_3 = input.nextInt();

        if (numero_1 >= numero_2 && numero_1 >= numero_3) {
            System.out.println("El número mayor es: " + numero_1);
        }
        else if (numero_2 >= numero_1 && numero_2 >= numero_3) {
            System.out.println("El número mayor es: " + numero_2);
        }
        else {
            System.out.println("El número mayor es: " + numero_3);
        }
    }


    /**  Escribe un programa que lea por teclado tres números enteros H, M, S correspondientes
         a hora, minutos y segundos respectivamente, y comprueba si la hora que indican es una hora válida.
    */
    public static void Ejercicio3() {

        int H;
        int M;
        int S;

        System.out.println("Introduce la hora: ");
        H = input.nextInt();

        System.out.println("Introduce los minutos: ");
        M = input.nextInt();

        System.out.println("Introduce los segundos: ");
        S = input.nextInt();

        if (H >= 0 && H < 24 && M >= 0 && M <= 59 && S >= 0 && S <= 59) {
            System.out.println("La hora es válida");
        }
        else {
            System.out.println("La hora no es válida");
        }
    }


    /**  Escribe un programa que pida por teclado un número entre 0 y 10, y muestre en pantalla
    el nombre en letras de ese número. Se debe controlar que se introduzca un número válido */

    public static void Ejercicio4() {

        int numero;

        System.out.println("Introduce un número entre 0 y 10: ");
        numero = input.nextInt();

        switch (numero) {
            case 0:
                System.out.println("Cero");
                break;

            case 1:
                System.out.println("Uno");
                break;

            case 2:
                System.out.println("Dos");
                break;

            case 3:
                System.out.println("Tres");
                break;

            case 4:
                System.out.println("Cuatro");
                break;

            case 5:
                System.out.println("Cinco");
                break;

            case 6:
                System.out.println("Seis");
                break;

            case 7:
                System.out.println("Siete");
                break;

            case 8:
                System.out.println("Ocho");
                break;

            case 9:
                System.out.println("Nueve");
                break;

            case 10:
                System.out.println("Diez");
                break;

            default:
                System.out.println("Número no válido");
                break;
        }
    }


    /**  Escribe un programa que realice lo contrario que el anterior, es decir pide un número en
    letras y enseña un número*/

    public static void Ejercicio5() {

        String numero;
        System.out.println("Introduce un numero entre 1 y 10: ");
        numero = input.nextLine();
        int palabra = Integer.parseInt(numero);

        switch (palabra) {
            case 1:
                System.out.println("Uno");
                break;
            case 2:
                System.out.println("Dos");
                break;
            case 3:
                System.out.println("Tres");
                break;
            case 4:
                System.out.println("Cuatro");
                break;
            case 5:
                System.out.println("Cinco");
                break;
            case 6:
                System.out.println("Seis");
                break;
            case 7:
                System.out.println("Siete");
                break;
            case 8:
                System.out.println("Ocho");
                break;
            case 9:
                System.out.println("Nueve");
                break;
            case 10:
                System.out.println("Diez");
                break;
        
            default:
                System.out.println("No se pudo realizar");
                break;
        }
    }


    // Ejercicio 6: Días del mes
    public static void Ejercicio6() {

        int mes;

        System.out.println("Introduce el número del mes: ");
        mes = input.nextInt();

        switch (mes) {

            case 1:
                System.out.println("Enero tiene 31 días");
                break;

            case 2:
                System.out.println("Febrero tiene 28 días");
                break;

            case 3:
                System.out.println("Marzo tiene 31 días");
                break;

            case 4:
                System.out.println("Abril tiene 30 días");
                break;

            case 5:
                System.out.println("Mayo tiene 31 días");
                break;

            case 6:
                System.out.println("Junio tiene 30 días");
                break;

            case 7:
                System.out.println("Julio tiene 31 días");
                break;

            case 8:
                System.out.println("Agosto tiene 31 días");
                break;

            case 9:
                System.out.println("Septiembre tiene 30 días");
                break;

            case 10:
                System.out.println("Octubre tiene 31 días");
                break;

            case 11:
                System.out.println("Noviembre tiene 30 días");
                break;

            case 12:
                System.out.println("Diciembre tiene 31 días");
                break;

            default:
                System.out.println("El número de mes no es válido");
                break;
        }
    }


    // Ejercicio 7: Nota final
    public static void Ejercicio7() {

        double nota_1;
        double nota_2;
        double nota_3;
        double media;

        System.out.println("Introduce la nota de la primera evaluación: ");
        nota_1 = input.nextDouble();

        System.out.println("Introduce la nota de la segunda evaluación: ");
        nota_2 = input.nextDouble();

        System.out.println("Introduce la nota de la tercera evaluación: ");
        nota_3 = input.nextDouble();

        if (nota_1 >= 5 && nota_2 >= 5 && nota_3 >= 5) {

            media = (nota_1 + nota_2 + nota_3) / 3;

            System.out.println("Las tres evaluaciones están aprobadas");
            System.out.println("La nota final es: " + media);
        }
        else {

            System.out.println("Debes recuperar:");

            if (nota_1 < 5) {
                System.out.println("Primera evaluación");
            }

            if (nota_2 < 5) {
                System.out.println("Segunda evaluación");
            }

            if (nota_3 < 5) {
                System.out.println("Tercera evaluación");
            }
        }
    }


    // Ejercicio 8: Sueldo del trabajador
    public static void Ejercicio8() {
        System.out.println("Introduce el número de horas: ");
        int numero_horas = input.nextInt();
        calcularSueldo(numero_horas);
        
    }

    public static int calcularSueldo (int numero_horas){

        if (numero_horas >= 150){
            int horas_extra = (numero_horas - 150);
            int sueldo = (numero_horas * 10) + (horas_extra * 20);
            return sueldo;
        }
        else{
            int sueldo = (150 * 10);
            return sueldo;
        }

        

        

        
            
        }


    // Ejercicio 9: Año bisiesto
    public static void Ejercicio9() {

        int año;

        System.out.println("Introduce un año: ");
        año = input.nextInt();

        if (año < 0) {
            System.out.println("El año no puede ser negativo");
        }
        else if ((año % 4 == 0 && año % 100 != 0) || año % 400 == 0) {
            System.out.println("El año es bisiesto");
        }
        else {
            System.out.println("El año no es bisiesto");
        }
    }


    public static void main(String[] args) {

        System.out.println("Pulsa ESPACIO para empezar... ");
         
            
        
        System.out.println("El número es " + numero_comprobación_clase);
            
        
        //Ejercicio1();
        //Ejercicio2();
        //Ejercicio3();
        //Ejercicio4();
        //Ejercicio5();
        //Ejercicio6();
        //Ejercicio7();
        //Ejercicio8();
        //Ejercicio9();
    }

    }
    


