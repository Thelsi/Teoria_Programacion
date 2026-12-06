
import java.util.Scanner;
public class Contrasena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contrasena = 6667;
        int ingreso, intentos = 0;
        while (intentos < 3) {
            System.out.println("Ingrese la contraseña:");
            ingreso = sc.nextInt();
            if (ingreso == contrasena) {
                System.out.println("Acceso permitido.");
                break;
            } else {
                intentos++;
                System.out.println("Contraseña incorrecta.");
            }
        }
        if (intentos == 3) {
            System.out.println("Programa bloqueado. Ha agotado sus intentos.");
        }
        sc.close();
    }
}