import java.util.Scanner;

public class R589 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, rechazadosGrupo, totalRechazados;
        int bajos, medios, altos;
        float saldo, mayor, menor, totalSaldos;
        float suma, promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        float[] totalGrupo = new float[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA BANCARIO =====");
            System.out.println("1. Registrar saldos");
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
                    totalSaldos = 0;
                    totalRechazados = 0;
                    bajos = 0;
                    medios = 0;
                    altos = 0;
                    mayor = 0;
                    menor = 10001;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        suma = 0;
                        float mayorGrupo = 0;
                        float menorGrupo = 10001;
                        rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese el saldo del cliente " + (j + 1) + ": ");
                            saldo = sc.nextFloat();

                            //Validacion de datos.
                            while (saldo < 0 || saldo > 10000) {
                                System.out.println("Error, el saldo debe estar entre 0 y 10000 dolares.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                saldo = sc.nextFloat();
                            }

                            //Acumulacion de saldos.
                            suma += saldo;
                            totalSaldos += saldo;

                            //Clasificacion de saldos.
                            if (saldo < 1000) {
                                bajos++;
                                System.out.println("Saldo bajo.");
                            } else if (saldo < 5000) {
                                medios++;
                                System.out.println("Saldo medio.");
                            } else {
                                altos++;
                                System.out.println("Saldo alto.");

                                if (saldo >= 8000) {
                                    System.out.println("Cliente destacado.");
                                }
                            }

                            //Calculo de mayor y menor.
                            if (saldo > mayorGrupo) {
                                mayorGrupo = saldo;
                            }

                            if (saldo < menorGrupo) {
                                menorGrupo = saldo;
                            }

                            if (saldo > mayor) {
                                mayor = saldo;
                            }

                            if (saldo < menor) {
                                menor = saldo;
                            }
                        }

                        //Resultados del grupo.
                        promedio = suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de saldos: $" + suma);
                        System.out.println("Promedio: $" + promedio);
                        System.out.println("Saldo maximo: $" + mayorGrupo);
                        System.out.println("Saldo minimo: $" + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = totalSaldos / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de saldos: $" + totalSaldos);
                    System.out.println("Promedio general: $" + promedioGeneral);
                    System.out.println("Saldo maximo: $" + mayor);
                    System.out.println("Saldo minimo: $" + menor);
                    System.out.println("Saldos bajos: " + bajos);
                    System.out.println("Saldos medios: " + medios);
                    System.out.println("Saldos altos: " + altos);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de saldos bajos: " + porcentaje + "%");

                    porcentaje = (float) medios * 100 / (grupos * 15);
                    System.out.println("Porcentaje de saldos medios: " + porcentaje + "%");

                    porcentaje = (float) altos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de saldos altos: " + porcentaje + "%");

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
                            System.out.println("Total de saldos: $" + totalGrupo[i]);
                            System.out.println("Promedio: $" + promedioGrupo[i]);
                        }
                    } else {
                        System.out.println("Primero debe registrar los saldos.");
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