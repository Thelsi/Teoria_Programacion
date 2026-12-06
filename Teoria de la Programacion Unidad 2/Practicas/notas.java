import java.util.Scanner;
public class notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float nota;
        System.out.println("Introduzca su calificación:");
        nota = sc.nextFloat();
        if (nota >= 9){
            System.out.println("Exelente");
        } else if (nota >=7) {
            System.out.println("Bueno");
        } else if (nota >=5){
            System.out.println("Requiere recuperación");
        } else if (nota < 5){
            System.out.println("Reporbado");
        }
        sc.close();      
    }
}
