import java.util.Scanner;

public class R590 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, produccion;
        int rechazadosGrupo, totalRechazados;
        int bajas, medias, altas;
        int mayor, menor, totalProduccion;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA DE PRODUCCION INDUSTRIAL =====");
            System.out.println("1. Registrar produccion");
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
                    totalProduccion = 0;
                    totalRechazados = 0;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    mayor = 0;
                    menor = 2001;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 2001;
                        rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese la produccion del operario " + (j + 1) + ": ");
                            produccion = sc.nextInt();

                            //Validacion de datos.
                            while (produccion < 10 || produccion > 2000) {
                                System.out.println("Error, la produccion debe estar entre 10 y 2000 unidades.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                produccion = sc.nextInt();
                            }

                            //Acumulacion de produccion.
                            suma += produccion;
                            totalProduccion += produccion;

                            //Clasificacion de produccion.
                            if (produccion < 500) {
                                bajas++;
                                System.out.println("Produccion baja.");
                            } else if (produccion < 1200) {
                                medias++;
                                System.out.println("Produccion media.");
                            } else {
                                altas++;
                                System.out.println("Produccion alta.");

                                if (produccion >= 1600) {
                                    System.out.println("Operario destacado.");
                                }
                            }

                            //Calculo de mayor y menor.
                            if (produccion > mayorGrupo) {
                                mayorGrupo = produccion;
                            }

                            if (produccion < menorGrupo) {
                                menorGrupo = produccion;
                            }

                            if (produccion > mayor) {
                                mayor = produccion;
                            }

                            if (produccion < menor) {
                                menor = produccion;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de unidades producidas: " + suma);
                        System.out.println("Promedio de produccion: " + promedio);
                        System.out.println("Produccion maxima: " + mayorGrupo);
                        System.out.println("Produccion minima: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalProduccion / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de unidades producidas: " + totalProduccion);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Produccion maxima: " + mayor);
                    System.out.println("Produccion minima: " + menor);
                    System.out.println("Produccion baja: " + bajas);
                    System.out.println("Produccion media: " + medias);
                    System.out.println("Produccion alta: " + altas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de produccion baja: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de produccion media: " + porcentaje + "%");

                    porcentaje = (float) altas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de produccion alta: " + porcentaje + "%");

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
                            System.out.println("Total de unidades: " + totalGrupo[i]);
                            System.out.println("Promedio: " + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar la produccion.");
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