import java.util.Scanner;
public class NumeroP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta;
        do {
            int numero, suma = 0;
            System.out.println("Introduzca el número y el programa le dirá si es un número perfecto");
            numero = sc.nextInt();
            for (int i = 1; i < numero; i++) {
                if (numero % i == 0) {
                    suma = suma + i;
                }
            }
            if (numero > 0 && suma == numero) {
                System.out.println("El número es perfecto");
            } else {
                System.out.println("El número no es perfecto.");
            }
            System.out.println("¿Desea comprobar otro número? (S/N)");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("S"));
        System.err.println("Programa finalizado, garcias por usarlo :)");
        sc.close();
    }
}