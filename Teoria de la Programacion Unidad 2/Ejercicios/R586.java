import java.util.Scanner;

public class R586 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, calificacion;
        int totalRechazados, rechazadosGrupo;
        int bajas, medias, altas;
        int mayor, menor, totalCalificaciones;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA DE CALIFICACIONES =====");
            System.out.println("1. Registrar calificaciones");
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
                    totalCalificaciones = 0;
                    totalRechazados = 0;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    mayor = 0;
                    menor = 101;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 101;
                        rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese la calificacion del estudiante " + (j + 1) + ": ");
                            calificacion = sc.nextInt();

                            //Validacion de datos.
                            while (calificacion < 0 || calificacion > 100) {
                                System.out.println("Error, la calificacion debe estar entre 0 y 100.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                calificacion = sc.nextInt();
                            }

                            //Acumulacion de calificaciones.
                            suma += calificacion;
                            totalCalificaciones += calificacion;

                            //Clasificacion del rendimiento.
                            if (calificacion < 60) {
                                bajas++;
                                System.out.println("Rendimiento bajo.");
                            } else if (calificacion < 80) {
                                medias++;
                                System.out.println("Rendimiento medio.");
                            } else {
                                altas++;
                                System.out.println("Rendimiento alto.");

                                if (calificacion >= 90) {
                                    System.out.println("Estudiante destacado.");
                                }
                            }

                            //Calculo de mayor y menor.
                            if (calificacion > mayorGrupo) {
                                mayorGrupo = calificacion;
                            }

                            if (calificacion < menorGrupo) {
                                menorGrupo = calificacion;
                            }

                            if (calificacion > mayor) {
                                mayor = calificacion;
                            }

                            if (calificacion < menor) {
                                menor = calificacion;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de calificaciones: " + suma);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Calificacion maxima: " + mayorGrupo);
                        System.out.println("Calificacion minima: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalCalificaciones / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de puntos: " + totalCalificaciones);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Calificacion maxima: " + mayor);
                    System.out.println("Calificacion minima: " + menor);
                    System.out.println("Rendimiento bajo: " + bajas);
                    System.out.println("Rendimiento medio: " + medias);
                    System.out.println("Rendimiento alto: " + altas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de rendimiento bajo: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de rendimiento medio: " + porcentaje + "%");

                    porcentaje = (float) altas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de rendimiento alto: " + porcentaje + "%");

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
                            System.out.println("Total de calificaciones: " + totalGrupo[i]);
                            System.out.println("Promedio: " + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar las calificaciones.");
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