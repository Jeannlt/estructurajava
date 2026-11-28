/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double numero;
        int cantidad = 0;
        double suma = 0;

        System.out.print("Ingrese un número positivo (o un negativo para terminar): ");
        numero = sc.nextDouble();

        while (numero >= 0) {
            suma += numero;
            cantidad++;
            System.out.print("Ingrese otro número positivo (o un negativo para terminar): ");
            numero = sc.nextDouble();
        }

        System.out.println("\n--- Resumen ---");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        sc.close();
    }
}
