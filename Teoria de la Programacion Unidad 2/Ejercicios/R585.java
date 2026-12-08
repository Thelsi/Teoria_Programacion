import java.util.Scanner;

public class R585 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, paquetes;
        int totalRechazados;
        int bajas, medias, altas;
        int mayor, menor, totalPaquetes;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== DISTRIBUCION LOGISTICA =====");
            System.out.println("1. Registrar entregas");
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
                    totalPaquetes = 0;
                    totalRechazados = 0;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    mayor = 0;
                    menor = 501;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 501;
                        int rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese los paquetes entregados por el repartidor " + (j + 1) + ": ");
                            paquetes = sc.nextInt();

                            //Validacion de datos.
                            while (paquetes < 0 || paquetes > 500) {
                                System.out.println("Error, los paquetes deben estar entre 0 y 500.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                paquetes = sc.nextInt();
                            }

                            //Acumulacion de paquetes.
                            suma += paquetes;
                            totalPaquetes += paquetes;

                            //Clasificacion de entregas.
                            if (paquetes < 100) {
                                bajas++;
                                System.out.println("Entregas bajas.");
                            } else if (paquetes < 300) {
                                medias++;
                                System.out.println("Entregas medias.");
                            } else {
                                altas++;
                                System.out.println("Entregas altas.");
                            }

                            //Identificacion de repartidores destacados.
                            if (paquetes >= 400) {
                                System.out.println("Repartidor destacado.");
                            }

                            //Calculo de mayor y menor.
                            if (paquetes > mayorGrupo) {
                                mayorGrupo = paquetes;
                            }

                            if (paquetes < menorGrupo) {
                                menorGrupo = paquetes;
                            }

                            if (paquetes > mayor) {
                                mayor = paquetes;
                            }

                            if (paquetes < menor) {
                                menor = paquetes;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de paquetes: " + suma);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Mayor cantidad de paquetes: " + mayorGrupo);
                        System.out.println("Menor cantidad de paquetes: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalPaquetes / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de paquetes entregados: " + totalPaquetes);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Mayor cantidad de paquetes: " + mayor);
                    System.out.println("Menor cantidad de paquetes: " + menor);
                    System.out.println("Entregas bajas: " + bajas);
                    System.out.println("Entregas medias: " + medias);
                    System.out.println("Entregas altas: " + altas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de entregas bajas: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de entregas medias: " + porcentaje + "%");

                    porcentaje = (float) altas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de entregas altas: " + porcentaje + "%");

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

                    registrado = true;
                    break;

                case 2:
                    //Consulta de resultados.
                    if (registrado) {
                        System.out.println("\n===== CONSULTA DE RESULTADOS =====");

                        for (int i = 0; i < grupos; i++) {
                            System.out.println("Grupo " + (i + 1));
                            System.out.println("Total de paquetes: " + totalGrupo[i]);
                            System.out.println("Promedio: " + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar las entregas.");
                    }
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
