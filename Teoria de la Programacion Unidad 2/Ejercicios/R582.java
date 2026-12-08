import java.util.Scanner;

public class R582 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos, horas;
        int totalHoras, totalRechazados;
        int bajas, medias, altas;
        int mayor, menor;
        float promedio, promedioGeneral, porcentaje;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== CONTROL DE ASISTENCIA =====");
            System.out.println("1. Registrar asistencia");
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
                    totalHoras = 0;
                    totalRechazados = 0;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    mayor = 0;
                    menor = 241;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int contador = 0;
                        int rechazadosGrupo = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 241;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese las horas trabajadas del registro " + (j + 1) + ": ");
                            horas = sc.nextInt();

                            //Validacion de datos.
                            while (horas < 0 || horas > 240) {
                                System.out.println("Error, las horas deben estar entre 0 y 240.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                horas = sc.nextInt();
                            }

                            //Acumulacion de horas.
                            suma += horas;
                            totalHoras += horas;
                            contador++;

                            //Clasificacion de asistencia.
                            if (horas < 80) {
                                bajas++;
                                System.out.println("Asistencia baja.");
                            } else if (horas < 160) {
                                medias++;
                                System.out.println("Asistencia media.");
                            } else {
                                altas++;
                                System.out.println("Asistencia alta.");
                            }

                            //Identificacion de registros especiales.
                            if (horas >= 200) {
                                System.out.println("Registro especial: trabajador con 200 o mas horas.");
                            }

                            //Calculo de mayor y menor.
                            if (horas > mayorGrupo) {
                                mayorGrupo = horas;
                            }

                            if (horas < menorGrupo) {
                                menorGrupo = horas;
                            }

                            if (horas > mayor) {
                                mayor = horas;
                            }

                            if (horas < menor) {
                                menor = horas;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / contador;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de horas: " + suma);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Mayor cantidad de horas: " + mayorGrupo);
                        System.out.println("Menor cantidad de horas: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalHoras / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de horas trabajadas: " + totalHoras);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Mayor cantidad de horas: " + mayor);
                    System.out.println("Menor cantidad de horas: " + menor);
                    System.out.println("Asistencias bajas: " + bajas);
                    System.out.println("Asistencias medias: " + medias);
                    System.out.println("Asistencias altas: " + altas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de asistencia baja: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de asistencia media: " + porcentaje + "%");

                    porcentaje = (float) altas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de asistencia alta: " + porcentaje + "%");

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
