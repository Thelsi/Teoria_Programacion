import java.util.Scanner;

public class Beca {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float calificacion;
    int materiasReprobadas;
    System.out.println("Sistema de becas de la UNL.");
    System.out.println("Introduzca su calificacion");
    calificacion = sc.nextFloat();
    System.out.println("¿Cuántas materias ha reprobado?");
    materiasReprobadas = sc.nextInt();
    if (calificacion >= 9 && materiasReprobadas == 0){
    System.out.println("Beca completa");
    } else if (calificacion >= 8 && materiasReprobadas <= 1){
        System.out.println("Beca media.");
    } else {
        System.out.println("Lo sentimos, usted no tiene la beca xddd");
    }
    sc.close();
    }
    
}
