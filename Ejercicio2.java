/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;
        int suma, resta, multiplicacion, residuo;
        double division;

        System.out.print("Ingrese el primer número entero: ");
        num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        num2 = sc.nextInt();

        suma = num1 + num2;
        resta = num1 - num2;
        multiplicacion = num1 * num2;

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        if (num2 != 0) {
            division = (double) num1 / num2;
            residuo = num1 % num2;
            System.out.printf("División: %.2f%n", division);
            System.out.println("Residuo: " + residuo);
        } else {
            System.out.println("División: No se puede dividir para cero.");
            System.out.println("Residuo: No se puede calcular con divisor cero.");
        }

        sc.close();
    }
}
