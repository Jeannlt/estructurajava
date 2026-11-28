/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        int edad;
        String carrera;
        double estatura;

        System.out.print("Ingrese su nombre completo: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        sc.nextLine(); // Limpiar el salto de línea pendiente

        System.out.print("Ingrese su carrera: ");
        carrera = sc.nextLine();

        System.out.print("Ingrese su estatura (en metros, ej. 1.72): ");
        estatura = sc.nextDouble();

        System.out.println("\n--- Datos ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");

        sc.close();
    }
}
