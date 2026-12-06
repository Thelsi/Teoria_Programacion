
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option = 1;
        int contador = 0;
        int edad = 0;
        float promedio = 0.0f;
        while(option == 1){
            System.out.println("Ingrese la edad:");
            edad = edad + sc.nextInt();
            contador++;
            System.out.println("Presione 1 para seguir o 0 para salir:");
            option = sc.nextInt();
        }
        if(contador > 0){
            promedio = (float) edad / contador;
            System.out.println("El promedio es: " + promedio);
        } else {
            System.out.println("No se ingresaron edades.");
        }
        sc.close();
    }
}

