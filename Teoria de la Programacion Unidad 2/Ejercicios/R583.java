import java.util.Scanner;

public class R583 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos;
        int totalRechazados;
        int pequenas, medianas, grandes;
        float importe, totalImportes, mayor, menor;
        float promedio, promedioGeneral, porcentaje;
        float iva, totalIVA, totalFactura;

        float[] totalGrupo = new float[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA DE FACTURACION =====");
            System.out.println("1. Registrar facturas");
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
                    totalImportes = 0;
                    totalRechazados = 0;
                    pequenas = 0;
                    medianas = 0;
                    grandes = 0;
                    mayor = 0;
                    menor = 10001;
                    totalIVA = 0;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        float suma = 0;
                        float mayorGrupo = 0;
                        float menorGrupo = 10001;
                        int rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de las 15 facturas.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese el importe de la factura " + (j + 1) + ": ");
                            importe = sc.nextFloat();

                            //Validacion de datos.
                            while (importe < 1 || importe > 10000) {
                                System.out.println("Error, el importe debe estar entre 1 y 10000.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                importe = sc.nextFloat();
                            }

                            //Calculo de impuestos.
                            iva = importe * 0.15f;
                            totalFactura = importe + iva;

                            //Acumulacion de importes.
                            suma += importe;
                            totalImportes += importe;
                            totalIVA += iva;

                            System.out.println("IVA (15%): $" + iva);
                            System.out.println("Total de la factura: $" + totalFactura);

                            //Clasificacion de facturas.
                            if (importe <= 100) {
                                pequenas++;
                                System.out.println("Factura pequena.");
                            } else if (importe <= 1000) {
                                medianas++;
                                System.out.println("Factura mediana.");
                            } else {
                                grandes++;
                                System.out.println("Factura grande.");
                            }

                            //Identificacion de facturas especiales.
                            if (importe >= 5000) {
                                System.out.println("Factura especial.");
                            }

                            //Calculo de mayor y menor.
                            if (importe > mayorGrupo) {
                                mayorGrupo = importe;
                            }

                            if (importe < menorGrupo) {
                                menorGrupo = importe;
                            }

                            if (importe > mayor) {
                                mayor = importe;
                            }

                            if (importe < menor) {
                                menor = importe;
                            }
                        }

                        //Resultados del grupo.
                        promedio = suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de importes: $" + suma);
                        System.out.println("Promedio: $" + promedio);
                        System.out.println("Mayor importe: $" + mayorGrupo);
                        System.out.println("Menor importe: $" + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = totalImportes / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de importes: $" + totalImportes);
                    System.out.println("Promedio general: $" + promedioGeneral);
                    System.out.println("Mayor factura: $" + mayor);
                    System.out.println("Menor factura: $" + menor);
                    System.out.println("Facturas pequenas: " + pequenas);
                    System.out.println("Facturas medianas: " + medianas);
                    System.out.println("Facturas grandes: " + grandes);
                    System.out.println("Total de IVA: $" + totalIVA);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) pequenas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de facturas pequenas: " + porcentaje + "%");

                    porcentaje = (float) medianas * 100 / (grupos * 15);
                    System.out.println("Porcentaje de facturas medianas: " + porcentaje + "%");

                    porcentaje = (float) grandes * 100 / (grupos * 15);
                    System.out.println("Porcentaje de facturas grandes: " + porcentaje + "%");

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
