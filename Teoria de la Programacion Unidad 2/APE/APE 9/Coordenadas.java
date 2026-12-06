import java.util.Scanner;
public class Coordenadas {
    public static void main(String[] args) {
        
        //Declaración del objeto Scanner para leer datos
        Scanner sc = new Scanner(System.in);
        
        //Declaración de variables
        String entrada, datoX, datoY;
        double x, y, latitud, longitud;
        double pi = 3.14159265;
        int posicion, i, n;

        //Ciclo que permite repetir el programa
        do {

            //Solicitar las coordenadas al usuario
            System.out.println("Ingrese las coordenadas (x, y) o escriba salir para terminar:");
            entrada = sc.nextLine();

            //Comprobar si el usuario desea salir
            if (!entrada.equalsIgnoreCase("salir")) {

                posicion = 0;
                i = 0;
                n = entrada.length();

                //Buscar la posición de la coma
                while (i < n) {
                    if (entrada.charAt(i) == ',') {
                        posicion = i;
                    }
                    i++;
                }
                
                //Comprobar que se encontró la coma
                if (posicion > 0) {
                    try {

                        //Separar las coordenadas X e Y
                        datoX = entrada.substring(1, posicion).trim();
                        datoY = entrada.substring(posicion + 1, n - 1).trim();

                        //Convertir las cadenas a números decimales
                        x = Double.parseDouble(datoX);
                        y = Double.parseDouble(datoY);

                        //Calcular la longitud y la latitud angular
                        longitud = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
                        latitud = Math.atan2(y, x) * 180 / pi;

                        //Mostrar los resultados
                        System.out.println("Latitud: " + latitud);
                        System.out.println("Longitud: " + longitud);
                    } catch (Exception e) {

                        //Informar si los datos ingresados son incorrectos
                        System.out.println("No se ha podido leer sus coordenadas.");
                    }
                } else {

                    //Mensaje cuando no se encuentra la coma
                    System.out.println("No se ha podido leer sus coordenadas.");
                }
            }
        } while (!entrada.equalsIgnoreCase("salir"));

        //Finalizar el programa
        System.out.println("Programa finalizado.");
        sc.close();
    }
}
