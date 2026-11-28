/**
 * @author Jean Lucas Tituana Calderon
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final String CLAVE_CORRECTA = "java2026";
        String contrasena;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasena = sc.nextLine();

            if (!contrasena.equals(CLAVE_CORRECTA)) {
                System.out.println("Contraseña incorrecta. Intente nuevamente.");
            }
        } while (!contrasena.equals(CLAVE_CORRECTA));

        System.out.println("Acceso concedido.");

        sc.close();
    }
}
