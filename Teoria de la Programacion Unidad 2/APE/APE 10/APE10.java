//Contextualización del problema: Una cafetería ofrece diferentes productos con
//precios establecidos:
//○ Café: $1.50
//○ Sándwich: $2.50
//○ Jugo natural: $2.00
//Se desea crear un programa que permita calcular el total de ventas realizadas a
//varios clientes durante un día. El programa debe:
//○ Solicitar la cantidad de clientes a atender.
//Para cada cliente:
//○ Solicitar el nombre.
//○ Solicitar el tipo de producto (1 = Café, 2 = Sándwich, 3 = Jugo natural).
//○ Solicitar la cantidad de productos que desea comprar.
//○ Calcular y mostrar el valor a pagar según el producto seleccionado.
//○ Mostrar al final el total recaudado por todas las ventas.
//○ Si el usuario ingresa un número de producto inválido, el programa
//debe mostrar un mensaje de error y volver a solicitar el dato.
import java.util.Scanner;
public class APE10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Declaración de variables
        int clientes, cantidad, opcion, continuar;
        float precio, total_a_pagar, total_recaudado = 0;
        String nombre;
        //Palabras de bienvenida al usuario.
        System.out.println("Bienvenido a la cafetería 'Ing. José'");
        System.out.println("Ingrese la cantidad de clientes a atender:");
        clientes = sc.nextInt();
        sc.nextLine();
        //Bucle for y do-while para atender a cada cliente por separado.
        for (int i = 1; i <= clientes; i++) {
            total_a_pagar = 0;
            System.out.println("\nCliente #" + i);
            System.out.println("Ingrese su nombre:");
            nombre = sc.nextLine();
            do {
                System.out.println("\nPor favor, seleccione alguno de nuestros productos:");
                System.out.println("Café (1) - $1.50");
                System.out.println("Sandwich (2) - $2.50");
                System.out.println("Jugo natural (3) - $2.00");
                opcion = sc.nextInt();

                while (opcion < 1 || opcion > 3) {
                    System.out.println("Por favor, intente de nuevo con valores válidos.");
                    opcion = sc.nextInt();
                }

                System.out.println("Ingrese la cantidad de productos:");
                cantidad = sc.nextInt();
                if (opcion == 1) {
                    precio = 1.50f;
                } else if (opcion == 2) {
                    precio = 2.50f;
                } else {
                    precio = 2.00f;
                }
                total_a_pagar = total_a_pagar + (precio * cantidad);
                System.out.println("¿Desea agregar otro producto?");
                System.out.println("Si (1)");
                System.out.println("No (2)");
                continuar = sc.nextInt();

                while (continuar != 1 && continuar != 2) {
                    System.out.println("Ingrese una opción válida (1 o 2):");
                    continuar = sc.nextInt();
                }

            } while (continuar == 1);

            total_recaudado = total_recaudado + total_a_pagar;
            System.out.println("\nCliente: " + nombre);
            System.out.println("Total a pagar: $" + total_a_pagar);
            sc.nextLine();
        }
        System.out.println("\nRESUMEN DE VENTAS");
        System.out.println("Total de clientes atendidos: " + clientes);
        System.out.println("Total recaudado: $" + total_recaudado);
        sc.close();
    }
}