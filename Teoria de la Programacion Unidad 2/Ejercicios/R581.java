import java.util.Scanner;

public class R581 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos, noches;
        int totalNoches, totalRechazados;
        int cortas, medias, largas;
        int mayor, menor;
        float promedio, promedioGeneral, porcentaje;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== RESERVACIONES HOTELERAS =====");
            System.out.println("1. Registrar reservaciones");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    //Ingreso del numero de grupos.
                    System.out.print("Ingrese el numero de grupos: ");
                    grupos = sc.nextInt();

                    while (grupos < 1 || grupos > 100) {
                        System.out.println("Error, ingrese un numero entre 1 y 100.");
                        grupos = sc.nextInt();
                    }

                    //Inicializacion de variables.
                    totalNoches = 0;
                    totalRechazados = 0;
                    cortas = 0;
                    medias = 0;
                    largas = 0;
                    mayor = 0;
                    menor = 31;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int contador = 0;
                        int rechazadosGrupo = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 31;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de las 15 reservaciones.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese las noches de la reservacion " + (j + 1) + ": ");
                            noches = sc.nextInt();

                            //Validacion de datos.
                            while (noches < 1 || noches > 30) {
                                System.out.println("Error, las noches deben estar entre 1 y 30.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                noches = sc.nextInt();
                            }

                            //Acumulacion de noches.
                            suma += noches;
                            totalNoches += noches;
                            contador++;

                            //Clasificacion de reservaciones.
                            if (noches <= 7) {
                                cortas++;
                                System.out.println("Reservacion corta.");
                            } else if (noches <= 15) {
                                medias++;
                                System.out.println("Reservacion media.");
                            } else {
                                largas++;
                                System.out.println("Reservacion larga.");
                            }

                            //Identificacion de reservaciones especiales.
                            if (noches >= 20) {
                                System.out.println("Reservacion especial.");
                            }

                            //Calculo de mayor y menor.
                            if (noches > mayorGrupo) {
                                mayorGrupo = noches;
                            }

                            if (noches < menorGrupo) {
                                menorGrupo = noches;
                            }

                            if (noches > mayor) {
                                mayor = noches;
                            }

                            if (noches < menor) {
                                menor = noches;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / contador;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de noches: " + suma);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Mayor cantidad: " + mayorGrupo);
                        System.out.println("Menor cantidad: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalNoches / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de noches: " + totalNoches);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Mayor reservacion: " + mayor);
                    System.out.println("Menor reservacion: " + menor);
                    System.out.println("Reservaciones cortas: " + cortas);
                    System.out.println("Reservaciones medias: " + medias);
                    System.out.println("Reservaciones largas: " + largas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) cortas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de reservaciones cortas: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de reservaciones medias: " + porcentaje + "%");

                    porcentaje = (float) largas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de reservaciones largas: " + porcentaje + "%");

                    //Comparacion entre grupos.
                    System.out.println("\n===== COMPARACION DE GRUPOS =====");
                    for (int i = 0; i < grupos; i++) {
                        System.out.println("Grupo " + (i + 1) + ": " + promedioGrupo[i]);

                        if (promedioGrupo[i] > promedioGeneral) {
                            System.out.println("Superior al promedio general.");
                        } else if (promedioGrupo[i] < promedioGeneral) {
                            System.out.println("Inferior al promedio general.");
                        } else {
                            System.out.println("Igual al promedio general.");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n===== CONSULTA DE RESULTADOS =====");
                    System.out.println("Los resultados se muestran al finalizar cada ejecucion.");
                    break;

                case 3:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 3);

        sc.close();
    }
}
