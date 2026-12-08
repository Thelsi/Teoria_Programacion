import java.util.Scanner;

public class R584 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, puntos;
        int totalRechazados;
        int bajos, medios, altos;
        int mayor, menor, totalPuntos;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== ADMINISTRACION DE ACADEMIA =====");
            System.out.println("1. Registrar evaluaciones");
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
                    totalPuntos = 0;
                    totalRechazados = 0;
                    bajos = 0;
                    medios = 0;
                    altos = 0;
                    mayor = 0;
                    menor = 101;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 101;
                        int rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de las 15 evaluaciones.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese los puntos del participante " + (j + 1) + ": ");
                            puntos = sc.nextInt();

                            //Validacion de datos.
                            while (puntos < 0 || puntos > 100) {
                                System.out.println("Error, los puntos deben estar entre 0 y 100.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                puntos = sc.nextInt();
                            }

                            //Acumulacion de puntos.
                            suma += puntos;
                            totalPuntos += puntos;

                            //Clasificacion de participantes.
                            if (puntos < 60) {
                                bajos++;
                                System.out.println("Nivel bajo.");
                            } else if (puntos < 80) {
                                medios++;
                                System.out.println("Nivel medio.");
                            } else {
                                altos++;
                                System.out.println("Nivel alto.");
                            }

                            //Identificacion de participantes destacados.
                            if (puntos >= 90) {
                                System.out.println("Rendimiento destacado.");
                            }

                            //Calculo de mayor y menor.
                            if (puntos > mayorGrupo) {
                                mayorGrupo = puntos;
                            }

                            if (puntos < menorGrupo) {
                                menorGrupo = puntos;
                            }

                            if (puntos > mayor) {
                                mayor = puntos;
                            }

                            if (puntos < menor) {
                                menor = puntos;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de puntos: " + suma);
                        System.out.println("Promedio: " + promedio);
                        System.out.println("Mayor puntuacion: " + mayorGrupo);
                        System.out.println("Menor puntuacion: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalPuntos / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de puntos: " + totalPuntos);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Mayor puntuacion: " + mayor);
                    System.out.println("Menor puntuacion: " + menor);
                    System.out.println("Participantes con nivel bajo: " + bajos);
                    System.out.println("Participantes con nivel medio: " + medios);
                    System.out.println("Participantes con nivel alto: " + altos);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de nivel bajo: " + porcentaje + "%");

                    porcentaje = (float) medios * 100 / (grupos * 15);
                    System.out.println("Porcentaje de nivel medio: " + porcentaje + "%");

                    porcentaje = (float) altos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de nivel alto: " + porcentaje + "%");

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
                            System.out.println("Total de puntos: " + totalGrupo[i]);
                            System.out.println("Promedio: " + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar las evaluaciones.");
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
