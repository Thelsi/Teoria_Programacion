import java.util.Scanner;

public class R588 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion, grupos = 0, stock;
        int rechazadosGrupo, totalRechazados;
        int bajos, medios, altos;
        int mayor, menor, totalStock;
        float promedio, promedioGeneral, porcentaje;
        boolean registrado = false;

        int[] totalGrupo = new int[100];
        float[] promedioGrupo = new float[100];

        //Menu principal.
        do {
            System.out.println("\n===== SISTEMA DE ADMINISTRACION DE INVENTARIO =====");
            System.out.println("1. Registrar productos");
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
                    totalStock = 0;
                    totalRechazados = 0;
                    bajos = 0;
                    medios = 0;
                    altos = 0;
                    mayor = 0;
                    menor = 1001;

                    //Procesamiento de grupos.
                    for (int i = 0; i < grupos; i++) {
                        int suma = 0;
                        int mayorGrupo = 0;
                        int menorGrupo = 1001;
                        rechazadosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        //Ingreso de los 15 registros.
                        for (int j = 0; j < 15; j++) {
                            System.out.print("Ingrese el stock del producto " + (j + 1) + ": ");
                            stock = sc.nextInt();

                            //Validacion de datos.
                            while (stock < 0 || stock > 1000) {
                                System.out.println("Error, el stock debe estar entre 0 y 1000 unidades.");
                                rechazadosGrupo++;
                                System.out.print("Ingrese nuevamente: ");
                                stock = sc.nextInt();
                            }

                            //Acumulacion de stock.
                            suma += stock;
                            totalStock += stock;

                            //Clasificacion del inventario.
                            if (stock < 100) {
                                bajos++;
                                System.out.println("Stock bajo.");

                                if (stock < 50) {
                                    System.out.println("Producto critico.");
                                }
                            } else if (stock < 500) {
                                medios++;
                                System.out.println("Stock medio.");
                            } else {
                                altos++;
                                System.out.println("Stock alto.");
                            }

                            //Calculo de mayor y menor.
                            if (stock > mayorGrupo) {
                                mayorGrupo = stock;
                            }

                            if (stock < menorGrupo) {
                                menorGrupo = stock;
                            }

                            if (stock > mayor) {
                                mayor = stock;
                            }

                            if (stock < menor) {
                                menor = stock;
                            }
                        }

                        //Resultados del grupo.
                        promedio = (float) suma / 15;
                        totalGrupo[i] = suma;
                        promedioGrupo[i] = promedio;
                        totalRechazados += rechazadosGrupo;

                        //Informe parcial.
                        System.out.println("\n===== INFORME DEL GRUPO =====");
                        System.out.println("Total de unidades: " + suma);
                        System.out.println("Promedio de stock: " + promedio);
                        System.out.println("Stock maximo: " + mayorGrupo);
                        System.out.println("Stock minimo: " + menorGrupo);
                        System.out.println("Registros rechazados: " + rechazadosGrupo);
                    }

                    //Informe general.
                    promedioGeneral = (float) totalStock / (grupos * 15);

                    System.out.println("\n===== INFORME GENERAL =====");
                    System.out.println("Total de grupos: " + grupos);
                    System.out.println("Total de unidades: " + totalStock);
                    System.out.println("Promedio general: " + promedioGeneral);
                    System.out.println("Stock maximo: " + mayor);
                    System.out.println("Stock minimo: " + menor);
                    System.out.println("Productos con stock bajo: " + bajos);
                    System.out.println("Productos con stock medio: " + medios);
                    System.out.println("Productos con stock alto: " + altos);
                    System.out.println("Registros rechazados: " + totalRechazados);

                    //Calculo de porcentajes.
                    porcentaje = (float) bajos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de stock bajo: " + porcentaje + "%");

                    porcentaje = (float) medios * 100 / (grupos * 15);
                    System.out.println("Porcentaje de stock medio: " + porcentaje + "%");

                    porcentaje = (float) altos * 100 / (grupos * 15);
                    System.out.println("Porcentaje de stock alto: " + porcentaje + "%");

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
                        System.out.println("Primero debe registrar los productos.");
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