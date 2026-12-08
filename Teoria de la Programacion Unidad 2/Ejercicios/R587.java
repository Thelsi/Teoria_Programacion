import java.util.Scanner;

public class R587 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, rechazadosGrupo;
        int bajas, medias, altas;
        int mayor, menor, totalRechazados;
        float venta, suma, totalVentas;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        float[] totalGrupo = new float[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA DE VENTAS COMERCIALES =====");
            System.out.println("1. Registrar ventas");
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
                    totalVentas = 0;
                    totalRechazados = 0;
                    bajas = 0;
                    medias = 0;
                    altas = 0;
                    mayor = 100;
                    menor = 5000;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        suma = 0;
                        float mayorGrupo = 100;
                        float menorGrupo = 5000;
                        rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese el total vendido por el vendedor " + (j + 1) + ": ");
                            venta = sc.nextFloat();

                            //Validacion de datos.
                            while (venta < 100 || venta > 5000) {
                                System.out.println("Error, las ventas deben estar entre 100 y 5000 dolares.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                venta = sc.nextFloat();
                            }

                            //Acumulacion de ventas.
                            suma += venta;
                            totalVentas += venta;

                            //Clasificacion de ventas.
                            if (venta < 1000) {
                                bajas++;
                                System.out.println("Ventas bajas.");
                            } else if (venta < 3000) {
                                medias++;
                                System.out.println("Ventas medias.");
                            } else {
                                altas++;
                                System.out.println("Ventas altas.");

                                if (venta >= 4000) {
                                    System.out.println("Vendedor destacado.");
                                }
                            }

                            //Calculo de mayor y menor.
                            if (venta > mayorGrupo) {
                                mayorGrupo = venta;
                            }

                            if (venta < menorGrupo) {
                                menorGrupo = venta;
                            }

                            if (venta > mayor) {
                                mayor = (int) venta;
                            }

                            if (venta < menor) {
                                menor = (int) venta;
                            }
                        }

                        //Resultados del grupo.
                        promedio = suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total vendido: $" + suma);
                        System.out.println("Promedio de ventas: $" + promedio);
                        System.out.println("Venta maxima: $" + mayorGrupo);
                        System.out.println("Venta minima: $" + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = totalVentas / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de ventas: $" + totalVentas);
                    System.out.println("Promedio general: $" + promedioGeneral);
                    System.out.println("Venta maxima: $" + mayor);
                    System.out.println("Venta minima: $" + menor);
                    System.out.println("Ventas bajas: " + bajas);
                    System.out.println("Ventas medias: " + medias);
                    System.out.println("Ventas altas: " + altas);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de ventas bajas: " + porcentaje + "%");

                    porcentaje = (float) medias * 100 / (grupos * 15);
                    System.out.println("Porcentaje de ventas medias: " + porcentaje + "%");

                    porcentaje = (float) altas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de ventas altas: " + porcentaje + "%");

                    //Comparacion entre grupos.
                    System.out.println("\n===== COMPARACION DE GRUPOS =====");
                    for (int i = 0; i < grupos; i++) {
                        System.out.println("Grupo " + (i + 1) + ": $" + promedioGrupo[i]);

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
                            System.out.println("Total vendido: $" + totalGrupo[i]);
                            System.out.println("Promedio: $" + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar las ventas.");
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