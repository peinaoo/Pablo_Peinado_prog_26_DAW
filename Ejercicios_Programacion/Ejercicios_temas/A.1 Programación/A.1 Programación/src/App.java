import java.util.Scanner;
public class App {

    public static String name;
    public static String last_name;
    public static int age;
    public static String correo;
    public static String horario = "Horario de clases: \n" +
            "Lunes: 8:00 - 10:00\n" +
            "Martes: 10:00 - 12:00\n" +
            "Miércoles: 14:00 - 16:00\n" +
            "Jueves: 16:00 - 18:00\n" +
            "Viernes: 18:00 - 20:00";

    public static String pirámide = 
            "    *\n" +
            "   ***\n" +
            "  *****\n" +
            " *******\n" +
            "*********";

    public static String pirámide_hueca = 
            "    *\n" +
            "   * *\n" +
            "  *   *\n" +
            " *     *\n" +
            "*********";
    public static String pirámide_invertida = 
            "*********\n" +
            " *     *\n" +
            "  *   *\n" +
            "   * *\n" +
            "    *\n" ;
           
            
            
            

    public static void Ejercicio1(){

        
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese su nombre:");
        String name = scanner.nextLine();
        System.out.println("Ingrese su apellido:");
        String last_name = scanner.nextLine();
        System.out.println(name + " " + last_name);

    }

    public static void Ejercicio2(){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su nombre:");
        String name = scanner.nextLine();
        System.out.println("Ingrese su apellido:");
        String last_name = scanner.nextLine();
        System.out.println("Ingrese su edad:");
        int age = scanner.nextInt();
        System.out.println("Ingrese su correo:");
        String correo = scanner.next();
    
        System.out.println(name + " " + last_name + "\n" + age + "\n" + correo);
        
        

    }
    public static void Ejercicio3(){

        System.out.println(horario);
        
        

    }

    public static void Ejercicio4(){

        System.out.println(horario);
        
        

    }

    public static void Ejercicio5(){

        System.out.println(pirámide);
        
        

    }
     public static void Ejercicio6(){

        System.out.println( pirámide_hueca);
        
        

    }
    public static void Ejercicio7(){

        System.out.println(pirámide_invertida);
        
        

    }
    

    public static void main(String[] args) throws Exception {


        Ejercicio1();
        Ejercicio2();
        Ejercicio3();
        Ejercicio4();
        Ejercicio5();
        Ejercicio6();
        Ejercicio7();














    }
}
