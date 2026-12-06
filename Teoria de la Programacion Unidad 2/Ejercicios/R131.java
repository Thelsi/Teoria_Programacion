// Programa para administrar la reservación de huéspedes en grupos de 15 personas.
import java.util.Scanner;

public class R131 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        // Declaración de variables.
        int cantidad, noches, mayor, menor, grupo, grupos, j;
        int intentosT, intentosF, nochesT;
        int nochesG = 0, intentosG = 0, intentosTg = 0, intentosFg = 0;
        int huespedesGrupo;
        int mayorG, menorG;
        int tipo, cortas, medias, largas;
        int cortasG = 0, mediasG = 0, largasG = 0;
        double promedio;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;
        
        // Proceso: Bucle para ejecutar el programa las veces que se requieran.
        do {
            
            // Inicialización de variables para el informe general.
            mayorG = 0;
            menorG = 30;
            nochesG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            cortasG = 0;
            mediasG = 0;
            largasG = 0;
            
            // Entrada de datos: Cantidad de huéspedes a hospedarse.
            System.out.println("Ingrese la cantidad de huéspedes:");
            cantidad = sc.nextInt();
            
            // Bucle en caso de incumplir con el límite de huéspedes.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }
            
            // Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;
            
            // Condición en caso de que la cantidad de huéspedes no sea un número divisible
            // para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }
            
            // Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                // Inicialización de variables por grupo.
                nochesT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 30;
                cortas = 0;
                medias = 0;
                largas = 0;

                huespedesGrupo = 15;
    
                // Condición para procesar el último grupo en caso de que
                // la cantidad de huéspedes introducida no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    huespedesGrupo = cantidad % 15;
                }
    
                // Proceso para solicitar la información a cada integrante del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= huespedesGrupo; j++) {

                    System.out.println("Huésped: " + j);
                    System.out.println("Ingrese la cantidad de noches:");
                    noches = sc.nextInt();
    
                    // Bucle en caso de no cumplir el límite de noches.
                    while (noches < 1 || noches > 30) {
                        System.out.println("Número de noches no válido. Intente nuevamente:");
                        noches = sc.nextInt();
    
                        // Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }
    
                    // Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;
    
                    // Proceso: Cálculo del total de noches por grupo.
                    nochesT = nochesT + noches;
                    nochesG = nochesG + noches;
    
                    // Proceso: Identificación del mayor y menor número de noches introducidas.
                    if (noches > mayor) {
                        mayor = noches;
                    }

                    if (noches < menor) {
                        menor = noches;
                    }

                    // Identificación del mayor y menor número de noches general.
                    if (noches > mayorG) {
                        mayorG = noches;
                    }

                    if (noches < menorG) {
                        menorG = noches;
                    }

                    // Clasificación mediante condiciones simples, dobles y anidadas.
                    if (noches <= 5) {
                        tipo = 1;

                        // Decisión anidada.
                        if (noches <= 2) {
                            detalle = "Muy corta";
                        } else {
                            detalle = "Corta";
                        }

                    } else {
                        // Condición doble y decisión anidada.
                        if (noches <= 15) {
                            tipo = 2;

                            if (noches <= 10) {
                                detalle = "Media";
                            } else {
                                detalle = "Media prolongada";
                            }

                        } else {
                            tipo = 3;

                            if (noches <= 22) {
                                detalle = "Larga";
                            } else {
                                detalle = "Muy larga";
                            }
                        }
                    }

                    // Condición múltiple: clasificación de las noches.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Estadía corta";
                            cortas++;
                            cortasG++;
                            break;

                        case 2:
                            clasificacion = "Estadía media";
                            medias++;
                            mediasG++;
                            break;

                        default:
                            clasificacion = "Estadía larga";
                            largas++;
                            largasG++;
                            break;
                    }

                    // Presentación de la clasificación de cada huésped.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }
    
                // Cálculo del promedio de noches por grupo.
                promedio = (double) nochesT / huespedesGrupo;
    
                // Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Huéspedes procesados: " + huespedesGrupo);
                System.out.println("Noches totales: " + nochesT);
                System.out.println("Promedio de noches: " + promedio);
                System.out.println("Menor número de noches: " + menor);
                System.out.println("Mayor número de noches: " + mayor);
                System.out.println("Intentos válidos: " + intentosT);
                System.out.println("Intentos incorrectos: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Estadías cortas: " + cortas);
                System.out.println("Estadías medias: " + medias);
                System.out.println("Estadías largas: " + largas);
            }

            // Determinación de la clasificación final.
            if (cortasG > mediasG && cortasG > largasG) {
                clasificacionFinal = "Estadía corta";
            } else {
                if (mediasG > cortasG && mediasG > largasG) {
                    clasificacionFinal = "Estadía media";
                } else {
                    if (largasG > cortasG && largasG > mediasG) {
                        clasificacionFinal = "Estadía larga";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            // Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de huéspedes procesados: " + cantidad);
            System.out.println("Total de noches: " + nochesG);
            System.out.println("Total de intentos incorrectos: " + intentosG);
            System.out.println("Intentos válidos: " + intentosTg);
            System.out.println("Intentos fallidos: " + intentosFg);
            System.out.println("Mayor número de noches: " + mayorG);
            System.out.println("Menor número de noches: " + menorG);
            System.out.println("Promedio general: " + ((double) nochesG / cantidad));
            System.out.println("Total de estadías cortas: " + cortasG);
            System.out.println("Total de estadías medias: " + mediasG);
            System.out.println("Total de estadías largas: " + largasG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);
            
        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}
