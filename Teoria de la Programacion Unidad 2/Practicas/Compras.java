
import java.util.Scanner;
public class Compras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad = 0;
        double precio, total = 0;
        double descuento = 0, totalPagar;
        String respuesta;
        // P
        do {
            System.out.println("Ingrese el precio del producto:");
            precio = sc.nextDouble();
            total = total + precio;
            cantidad++;
            System.out.println("¿Desea ingresar otro producto? (si/no)");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
        // Descuento
        if (total > 100) {
            descuento = total * 0.05;
        }
        totalPagar = total - descuento;
        // Datos de salida
        System.out.println("\nFactura");
        System.out.println("Cantidad de productos: " + cantidad);
        System.out.println("Subtotal: $" + total);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total a pagar: $" + totalPagar);

        sc.close();
    }
}
