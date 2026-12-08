//Programa para administrar las ventas de diferentes vendedores.
import java.util.Scanner;

public class R137 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, grupo, grupos, j;
        int validos, rechazados, vendedoresGrupo;
        int validosG, rechazadosG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        float totalVendido, mayor, menor;
        float totalGrupo, totalGeneral;
        float promedioGrupo, promedioGeneral;
        float porcentajeBajos, porcentajeMedios, porcentajeAltos;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        do {

            //Inicialización de acumuladores generales.
            mayor = 0;
            menor = 5000;
            totalGeneral = 0;
            validos = 0;
            rechazados = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Ingreso de la cantidad de vendedores.
            System.out.println("Ingrese la cantidad de vendedores:");
            cantidad = sc.nextInt();

            while (cantidad <= 0) {
                System.out.println("Cantidad no válida. Ingrese nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de grupos de 15 registros.
            grupos = cantidad / 15;

            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Procesamiento de los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de acumuladores por grupo.
                totalGrupo = 0;
                validosG = 0;
                rechazadosG = 0;
                bajos = 0;
                medios = 0;
                altos = 0;

                vendedoresGrupo = 15;

                if (grupo == grupos && cantidad % 15 != 0) {
                    vendedoresGrupo = cantidad % 15;
                }

                //Procesamiento de cada vendedor.
                for (j = 1; j <= vendedoresGrupo; j++) {

                    System.out.println("\nGrupo " + grupo + " - Vendedor " + j);
                    System.out.println("Ingrese el total vendido ($100 - $5000):");
                    totalVendido = sc.nextFloat();

                    //Validación de los datos ingresados.
                    while (totalVendido < 100 || totalVendido > 5000) {
                        System.out.println("Valor inválido. Ingrese nuevamente:");
                        totalVendido = sc.nextFloat();
                        rechazados++;
                        rechazadosG++;
                    }

                    validos++;
                    validosG++;

                    //Acumulación de valores.
                    totalGrupo += totalVendido;
                    totalGeneral += totalVendido;

                    //Determinación del mayor y menor valor.
                    if (totalVendido > mayor) {
                        mayor = totalVendido;
                    }

                    if (totalVendido < menor) {
                        menor = totalVendido;
                    }

                    //Clasificación mediante condiciones anidadas.
                    if (totalVendido <= 1500) {
                        tipo = 1;

                        if (totalVendido <= 500) {
                            detalle = "Ventas muy bajas";
                        } else {
                            if (totalVendido <= 1000) {
                                detalle = "Ventas bajas";
                            } else {
                                detalle = "Ventas moderadas";
                            }
                        }

                    } else {
                        if (totalVendido <= 3000) {
                            tipo = 2;

                            if (totalVendido <= 2000) {
                                detalle = "Ventas medias";
                            } else {
                                detalle = "Ventas medio altas";
                            }

                        } else {
                            tipo = 3;

                            if (totalVendido <= 4000) {
                                detalle = "Ventas altas";
                            } else {
                                detalle = "Ventas excelentes";
                            }
                        }
                    }

                    //Clasificación mediante estructura múltiple.
                    switch (tipo) {
                        case 1:
                            clasificacion = "Bajo";
                            bajos++;
                            bajosG++;
                            break;

                        case 2:
                            clasificacion = "Medio";
                            medios++;
                            mediosG++;
                            break;

                        default:
                            clasificacion = "Alto";
                            altos++;
                            altosG++;
                            break;
                    }

                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio del grupo.
                promedioGrupo = totalGrupo / vendedoresGrupo;

                //Informe parcial del grupo.
                System.out.println("\n--- INFORME DEL GRUPO " + grupo + " ---");
                System.out.println("Vendedores procesados: " + vendedoresGrupo);
                System.out.println("Registros válidos: " + validosG);
                System.out.println("Intentos rechazados: " + rechazadosG);
                System.out.println("Total vendido: $" + totalGrupo);
                System.out.println("Promedio de ventas: $" + promedioGrupo);
                System.out.println("Ventas bajas: " + bajos);
                System.out.println("Ventas medias: " + medios);
                System.out.println("Ventas altas: " + altos);
            }

            //Cálculo del promedio general.
            promedioGeneral = totalGeneral / validos;

            //Cálculo de porcentajes por clasificación.
            porcentajeBajos = (float) bajosG / validos * 100;
            porcentajeMedios = (float) mediosG / validos * 100;
            porcentajeAltos = (float) altosG / validos * 100;

            //Determinación de la clasificación final.
            if (bajosG > mediosG && bajosG > altosG) {
                clasificacionFinal = "Bajo";
            } else {
                if (mediosG > bajosG && mediosG > altosG) {
                    clasificacionFinal = "Medio";
                } else {
                    if (altosG > bajosG && altosG > mediosG) {
                        clasificacionFinal = "Alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n========== INFORME GENERAL ==========");
            System.out.println("Total de vendedores procesados: " + validos);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Intentos rechazados: " + rechazados);
            System.out.println("Total vendido: $" + totalGeneral);
            System.out.println("Promedio general: $" + promedioGeneral);
            System.out.println("Mayor venta: $" + mayor);
            System.out.println("Menor venta: $" + menor);

            System.out.println("\n--- PORCENTAJES DE CLASIFICACIÓN ---");
            System.out.println("Ventas bajas: " + porcentajeBajos + "%");
            System.out.println("Ventas medias: " + porcentajeMedios + "%");
            System.out.println("Ventas altas: " + porcentajeAltos + "%");

            System.out.println("\nClasificación final: " + clasificacionFinal);

            //Consulta para repetir el programa.
            System.out.println("\n¿Desea realizar otra operación? (S/N)");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}