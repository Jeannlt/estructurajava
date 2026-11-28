/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int suma = 0;
        double promedio;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número entero #" + i + ": ");
            numero = sc.nextInt();
            suma += numero;
        }

        promedio = (double) suma / 10;

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.printf("Promedio: %.2f%n", promedio);

        sc.close();
    }
}
