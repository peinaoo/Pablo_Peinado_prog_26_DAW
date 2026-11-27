import java.util.Arrays;
import java.util.Scanner;

public class desplazamiento_matrices {
    public static Scanner sc = new Scanner(System.in);

    public static int[] desplazamientoFuncional() {
        int[] matriz1 = new int[20];
        int reserva = 0;
        int valor_teclado = 0;
        do {
            System.out.println("Ingresa valor para matriz: " + Arrays.toString(matriz1));
            valor_teclado = sc.nextInt();

            for (int j = matriz1.length - 1; j > 0; j--) {
                Arrays.toString(matriz1);
                matriz1[j] = matriz1[j - 1];


            }
            matriz1[0] = valor_teclado;

        } while (valor_teclado != 0);

        System.out.println(Arrays.toString(matriz1));

        return null;
    }

    public static void main(String[] args) {
        desplazamientoFuncional();
    }
}
