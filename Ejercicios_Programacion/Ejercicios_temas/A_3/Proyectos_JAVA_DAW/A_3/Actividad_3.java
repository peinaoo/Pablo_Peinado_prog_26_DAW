package Proyectos_JAVA_DAW.A_3;


import java.util.Scanner;

/**
 * Actividad 3
 */
public class Actividad_3 {
        public static Scanner input = new Scanner(System.in);
        //Ejercicio 1: Construye un programa que pida dos números al usuario e indique cuál es mayor o si son iguales.

        public static void Ejercicio1(){
            double numero_1;
            double numero_2;

            System.out.println("Indica el primer número: ");
            
            numero_1 = input.nextDouble();

            System.out.println("Indica el primer número: ");
            
            numero_2 = input.nextDouble();

            if (numero_1 == numero_2){
                System.out.println("Los numeros son iguales");

            }
            else if (numero_1 < numero_2) {

                System.out.println("El numero_2 " + numero_2 + " es mayor que el numero_1 " + numero_1);

            }
            else if (numero_1 > numero_2) {

                System.out.println("El numero: " + numero_1 + " es mayor que el numero: " + numero_2);

            }

        /* 
        Ejercicio 2: Construye un programa que pida un número al usuario y nos indique si es par o impar.
        */

        }
        public static void Ejercicio2(){
            int numero_1;
            

            System.out.println("Introduce el número: ");
            numero_1 = input.nextInt();
            double resto = numero_1%2;
            if ((resto == 0)){
                System.out.println("El número es par");
            }
            else{
                System.out.println("El número es impar");
            }

 /* 
        • Ejercicio 3: Construye un programa que pida dos números al usuario y muestre el resultado de su
        división. Si el segundo número es 0, debe mostrar un mensaje de error.
        */ 
            }
            public static void Ejercicio3(){
            
            

            int numero_1;
            int numero_2;

            System.out.println("Indica el primer número: ");
            
            numero_1 = input.nextInt();

            System.out.println("Indica el primer número: ");
            
            numero_2 = input.nextInt();

            if (numero_2 == 0){
                System.out.println("No se ha podido realizar");

            }
            else{
                double división = numero_1 / numero_2;
                System.out.println("El resultado es " + división);
            }
            
            

        }
        /* Ejercicio 4: Construye un programa que pida dos números al usuario. Debe calcular el resultado de
        elevar el primero (base) al segundo (exponente) teniendo en cuenta lo siguiente: o Si el exponente es cero el resultado es 1
        o En cualquier otro caso calcula la potencia (Math.pow(base,exponente) es la función que
        calcula la potencia). */ 
            public static void Ejercicio4(){
            int numero_1;
            int numero_2;

            System.out.println("Indica la base: ");
            
            numero_1 = input.nextInt();

            System.out.println("Indica el exponente: ");
            
            numero_2 = input.nextInt();

            if (numero_2 == 0){
                
                System.out.println("El resultado es: 1");

            }
            else if (numero_1 < numero_2) {

                int resultado = Math.powExact(numero_1, numero_2);
                 System.out.println("El resultado es: " + resultado);

            }


            }
            /* 
        • Ejercicio 5: Construye un programa que exprese si un triángulo es isósceles, equilátero o escaleno y
        si es rectángulo. Para ello debe recibir por teclado 3 valores correspondiente a la medida de sus
        lados.
        */
           
    public static void ejercicio5() {

        System.out.print("Introduce el primer lado: ");
        double lado1 = input.nextDouble();

        System.out.print("Introduce el segundo lado: ");
        double lado2 = input.nextDouble();

        System.out.print("Introduce el tercer lado: ");
        double lado3 = input.nextDouble();

        // Tipo de triángulo
        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("El triángulo es equilátero");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("El triángulo es isósceles");
        } else {
            System.out.println("El triángulo es escaleno");
        }

        // Comprobar si es rectángulo, se usa Teorema de Pitágoras a^2 * b^2 = c^2

        if (lado1 > lado2 && lado1 > lado3){
            if (Math.pow(lado2, 2) + Math.pow(lado3, 2) == (Math.pow(lado1, 2))) {
                System.out.println("El triángulo es además rectángulo");
            }
        }
        else if(lado2 > lado1 && lado2 > lado3){
            if (Math.pow(lado1, 2) + Math.pow(lado3, 2) == (Math.pow(lado2, 2))) {
                System.out.println("El triángulo es además rectángulo");
            }
        }
        else if(lado3 > lado1 && lado3 > lado2){
            if (Math.pow(lado1, 2) + Math.pow(lado2, 2) == (Math.pow(lado3, 2))) {
                System.out.println("El triángulo es además rectángulo");
            }    

        }
    }
    
        /* 
        • Ejercicio 6: Un instituto está organizando un viaje y te piden que construyas un programa que
        calcule el coste total del viaje y lo que le supone a cada alumno en función de lo siguiente:
        o Si llegan a 50 alumnos o más, deberán pagar 40€ por alumno.
        o De 30 a 49 alumnos, deberán pagar 48€ por alumno.
        o De 20 a 29 alumnos, deberán pagar 56€ por alumno.
        o Menos de 20 alumnos, deberán abonar un total de 2000 euros en total.
        */
         public static void Ejercicio6(){
            
            

            int cantidad_alumnos;
            System.out.println("Alumnos: ");
            cantidad_alumnos = input.nextInt();
            double precio_total;
            
            switch (cantidad_alumnos /10) {
                case 0:
            
                case 1:
                    precio_total = 2000;
                    System.out.println("El precio es: " + 2000);
                    break;
                 

                case 2:
                    precio_total = cantidad_alumnos * 56;
                    System.out.println("El precio es: " + precio_total);
                    break;
                case 3:
                    precio_total = cantidad_alumnos * 48;
                    System.out.println("El precio es: " + precio_total);
                    break;
                case 4:
                    precio_total = cantidad_alumnos * 48;
                    System.out.println("El precio es: " + precio_total);
                    break;
                    
            
                default:
                    
                    precio_total = cantidad_alumnos * 40;
                    System.out.println("El precio es: " + precio_total);
                    
                    break;
            }
            
         }



        public static void main(String[] args) {
            
            //Ejercicio1();
            //Ejercicio2();
            //Ejercicio3();
            //Ejercicio4();
            //ejercicio5();
            //Ejercicio6();

        }




        


       


        




        
    
}