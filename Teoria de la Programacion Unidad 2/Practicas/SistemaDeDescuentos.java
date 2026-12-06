import java.util.Scanner;
public class SistemaDeDescuentos {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double subtotal, descuento = 0, total;
        int seleccion;
        System.out.println("Introduzca su subtotal");
        subtotal =sc.nextDouble();
        System.out.println("¿Qué tipo de cliente es?\n1 = frecuente\n2 = VIP\n3 = normal");
        seleccion = sc.nextInt();
        if (seleccion == 2 || subtotal > 200){
            descuento = subtotal * 0.15;
            total = subtotal - descuento;
        } else if (seleccion == 1 && subtotal >= 100){
            descuento = subtotal * 0.10;
            total = subtotal - descuento;
        } else {
            total = subtotal;
        }
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Descuento: " + descuento);
        System.out.println("Total: " + total);
        sc.close();
    }
}
