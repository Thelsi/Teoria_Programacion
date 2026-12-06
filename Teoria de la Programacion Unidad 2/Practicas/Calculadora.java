
import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        float a, b, c;
        int opcion = 0;
        int continuar = 1;
        Scanner scanner = new Scanner(System.in);
        do {
            // MENU
            System.out.println("\nBienvenido a la calculadora");
            System.out.println("Opcion 1: Suma");
            System.out.println("Opcion 2: Resta");
            System.out.println("Opcion 3: Multiplicacion");
            System.out.println("Opcion 4: Division");
            System.out.println("Seleccione una opcion:");
            opcion = scanner.nextInt();
            // DATOS
            System.out.println("Introduce el primer numero:");
            a = scanner.nextFloat();
            System.out.println("Introduce el segundo numero:");
            b = scanner.nextFloat();
            // OPERACIONES
            switch (opcion) {
                case 1:
                    c = a + b;
                    System.out.println("Resultado: " + c);
                    break;

                case 2:
                    c = a - b;
                    System.out.println("Resultado: " + c);
                    break;

                case 3:
                    c = a * b;
                    System.out.println("Resultado: " + c);
                    break;

                case 4:
                    if (b != 0) {
                        c = a / b;
                        System.out.println("Resultado: " + c);
                    } else {
                        System.out.println("Error: Division por cero.");
                    }
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
            System.out.println("\nDesea realizar otra operacion?");
            System.out.println("1. Si");
            System.out.println("0. No");
            continuar = scanner.nextInt();

        } while (continuar == 1);
        System.out.println("Final.");
        scanner.close();
    }
}
