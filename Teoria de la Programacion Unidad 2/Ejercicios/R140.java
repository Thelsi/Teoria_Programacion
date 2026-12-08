//Programa para administrar la producción de diferentes operarios.
import java.util.Scanner;

public class R140 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, grupo, grupos, j;
        int validos, rechazados, operariosGrupo;
        int validosG, rechazadosG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        int produccion, mayor, menor;
        int totalGrupo, totalGeneral;
        float promedioGrupo, promedioGeneral;
        float porcentajeBajos, porcentajeMedios, porcentajeAltos;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        do {

            //Inicialización de acumuladores generales.
            mayor = 0;
            menor = 2000;
            totalGeneral = 0;
            validos = 0;
            rechazados = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Ingreso de la cantidad de operarios.
            System.out.println("Ingrese la cantidad de operarios:");
            cantidad = sc.nextInt();

            while (cantidad <= 0) {
                System.out.println("Cantidad no válida. Ingrese nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de grupos de 15 registros.
            grupos = cantidad / 15;

            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Procesamiento de los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de acumuladores por grupo.
                totalGrupo = 0;
                validosG = 0;
                rechazadosG = 0;
                bajos = 0;
                medios = 0;
                altos = 0;

                operariosGrupo = 15;

                if (grupo == grupos && cantidad % 15 != 0) {
                    operariosGrupo = cantidad % 15;
                }

                //Procesamiento de cada operario.
                for (j = 1; j <= operariosGrupo; j++) {

                    System.out.println("\nGrupo " + grupo + " - Operario " + j);
                    System.out.println("Ingrese la producción (10 - 2000):");
                    produccion = sc.nextInt();

                    //Validación de los datos ingresados.
                    while (produccion < 10 || produccion > 2000) {
                        System.out.println("Valor inválido. Ingrese nuevamente:");
                        produccion = sc.nextInt();
                        rechazados++;
                        rechazadosG++;
                    }

                    validos++;
                    validosG++;

                    //Acumulación de valores.
                    totalGrupo += produccion;
                    totalGeneral += produccion;

                    //Determinación del mayor y menor valor.
                    if (produccion > mayor) {
                        mayor = produccion;
                    }

                    if (produccion < menor) {
                        menor = produccion;
                    }

                    //Clasificación mediante condiciones anidadas.
                    if (produccion <= 600) {
                        tipo = 1;

                        if (produccion <= 200) {
                            detalle = "Producción muy baja";
                        } else {
                            if (produccion <= 400) {
                                detalle = "Producción baja";
                            } else {
                                detalle = "Producción moderada";
                            }
                        }

                    } else {
                        if (produccion <= 1400) {
                            tipo = 2;

                            if (produccion <= 1000) {
                                detalle = "Producción media";
                            } else {
                                detalle = "Producción medio alta";
                            }

                        } else {
                            tipo = 3;

                            if (produccion <= 1700) {
                                detalle = "Producción alta";
                            } else {
                                detalle = "Producción excelente";
                            }
                        }
                    }

                    //Clasificación mediante estructura múltiple.
                    switch (tipo) {
                        case 1:
                            clasificacion = "Bajo";
                            bajos++;
                            bajosG++;
                            break;

                        case 2:
                            clasificacion = "Medio";
                            medios++;
                            mediosG++;
                            break;

                        default:
                            clasificacion = "Alto";
                            altos++;
                            altosG++;
                            break;
                    }

                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio del grupo.
                promedioGrupo = (float) totalGrupo / operariosGrupo;

                //Informe parcial del grupo.
                System.out.println("\n--- INFORME DEL GRUPO " + grupo + " ---");
                System.out.println("Operarios procesados: " + operariosGrupo);
                System.out.println("Registros válidos: " + validosG);
                System.out.println("Intentos rechazados: " + rechazadosG);
                System.out.println("Producción total: " + totalGrupo);
                System.out.println("Promedio de producción: " + promedioGrupo);
                System.out.println("Producción baja: " + bajos);
                System.out.println("Producción media: " + medios);
                System.out.println("Producción alta: " + altos);
            }

            //Cálculo del promedio general.
            promedioGeneral = (float) totalGeneral / validos;

            //Cálculo de porcentajes por clasificación.
            porcentajeBajos = (float) bajosG / validos * 100;
            porcentajeMedios = (float) mediosG / validos * 100;
            porcentajeAltos = (float) altosG / validos * 100;

            //Determinación de la clasificación final.
            if (bajosG > mediosG && bajosG > altosG) {
                clasificacionFinal = "Bajo";
            } else {
                if (mediosG > bajosG && mediosG > altosG) {
                    clasificacionFinal = "Medio";
                } else {
                    if (altosG > bajosG && altosG > mediosG) {
                        clasificacionFinal = "Alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n========== INFORME GENERAL ==========");
            System.out.println("Total de operarios procesados: " + validos);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Intentos rechazados: " + rechazados);
            System.out.println("Producción total: " + totalGeneral);
            System.out.println("Promedio general: " + promedioGeneral);
            System.out.println("Mayor producción: " + mayor);
            System.out.println("Menor producción: " + menor);

            System.out.println("\n--- PORCENTAJES DE CLASIFICACIÓN ---");
            System.out.println("Producción baja: " + porcentajeBajos + "%");
            System.out.println("Producción media: " + porcentajeMedios + "%");
            System.out.println("Producción alta: " + porcentajeAltos + "%");

            System.out.println("\nClasificación final: " + clasificacionFinal);

            //Consulta para repetir el programa.
            System.out.println("\n¿Desea realizar otra operación? (S/N)");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}