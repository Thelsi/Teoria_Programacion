//Transformación de coordenadas
import java.util.Scanner;
public class Coordenadas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String coor = "";
        String numero = "";
        int i = 0;
        System.out.println("Ingrese las coordenadas:");
        coor = sc.nextLine();
        while (i < coor.length()) {
            char caracter = coor.charAt(i);
            if (caracter == ';') {
                System.out.println("Numero: " + numero);
                numero = "";
            } else if (caracter != '(' && caracter != ')' && caracter != ' ') {
                numero = numero + caracter;
            }
            i++;
        }
        if (!numero.isEmpty()) {
            System.out.println("Numero: " + numero);
        }
        sc.close();
    }
}