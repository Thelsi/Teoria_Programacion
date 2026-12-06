import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        int a;
        long factorial = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca un numero:");
        a = sc.nextInt();
        for (int i = 1; i <= a; i++) {
            factorial = factorial * i;
        }
        System.out.println("El factorial es: " + factorial);
        sc.close();
    }
}
