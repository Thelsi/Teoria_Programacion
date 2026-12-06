import java.util.Scanner;
public class Tabla {
    public static void main(String[] args) {
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca un numero:");
        a = sc.nextInt();
        System.out.println("Hasta que numero desea la tabla?: ");
        b = sc.nextInt();
        for (int i = 1; i <= b; i++){
            System.out.println(a);
            a = a * i;
            i = i + 1;
        }
        sc.close();
    }
}
