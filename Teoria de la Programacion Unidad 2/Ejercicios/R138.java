//Programa para administrar las existencias de diferentes productos.
import java.util.Scanner;

public class R138 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, grupo, grupos, j;
        int validos, rechazados, productosGrupo;
        int validosG, rechazadosG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        int stock, mayor, menor;
        int totalGrupo, totalGeneral;
        float promedioGrupo, promedioGeneral;
        float porcentajeBajos, porcentajeMedios, porcentajeAltos;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        do {

            //Inicialización de acumuladores generales.
            mayor = 0;
            menor = 1000;
            totalGeneral = 0;
            validos = 0;
            rechazados = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Ingreso de la cantidad de productos.
            System.out.println("Ingrese la cantidad de productos:");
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

                productosGrupo = 15;

                if (grupo == grupos && cantidad % 15 != 0) {
                    productosGrupo = cantidad % 15;
                }

                //Procesamiento de cada producto.
                for (j = 1; j <= productosGrupo; j++) {

                    System.out.println("\nGrupo " + grupo + " - Producto " + j);
                    System.out.println("Ingrese el stock (0 - 1000):");
                    stock = sc.nextInt();

                    //Validación de los datos ingresados.
                    while (stock < 0 || stock > 1000) {
                        System.out.println("Valor inválido. Ingrese nuevamente:");
                        stock = sc.nextInt();
                        rechazados++;
                        rechazadosG++;
                    }

                    validos++;
                    validosG++;

                    //Acumulación de valores.
                    totalGrupo += stock;
                    totalGeneral += stock;

                    //Determinación del mayor y menor valor.
                    if (stock > mayor) {
                        mayor = stock;
                    }

                    if (stock < menor) {
                        menor = stock;
                    }

                    //Clasificación mediante condiciones anidadas.
                    if (stock <= 300) {
                        tipo = 1;

                        if (stock <= 100) {
                            detalle = "Stock muy bajo";
                        } else {
                            if (stock <= 200) {
                                detalle = "Stock bajo";
                            } else {
                                detalle = "Stock moderado";
                            }
                        }

                    } else {
                        if (stock <= 700) {
                            tipo = 2;

                            if (stock <= 500) {
                                detalle = "Stock medio";
                            } else {
                                detalle = "Stock medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (stock <= 850) {
                                detalle = "Stock alto";
                            } else {
                                detalle = "Stock excelente";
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
                promedioGrupo = (float) totalGrupo / productosGrupo;

                //Informe parcial del grupo.
                System.out.println("\n--- INFORME DEL GRUPO " + grupo + " ---");
                System.out.println("Productos procesados: " + productosGrupo);
                System.out.println("Registros válidos: " + validosG);
                System.out.println("Intentos rechazados: " + rechazadosG);
                System.out.println("Stock total: " + totalGrupo);
                System.out.println("Promedio de stock: " + promedioGrupo);
                System.out.println("Stock bajo: " + bajos);
                System.out.println("Stock medio: " + medios);
                System.out.println("Stock alto: " + altos);
            }

            //Cálculo del promedio general.
            promedioGeneral = (float) totalGeneral / validos;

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
            System.out.println("Total de productos procesados: " + validos);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Intentos rechazados: " + rechazados);
            System.out.println("Stock total: " + totalGeneral);
            System.out.println("Promedio general: " + promedioGeneral);
            System.out.println("Mayor stock: " + mayor);
            System.out.println("Menor stock: " + menor);

            System.out.println("\n--- PORCENTAJES DE CLASIFICACIÓN ---");
            System.out.println("Stock bajo: " + porcentajeBajos + "%");
            System.out.println("Stock medio: " + porcentajeMedios + "%");
            System.out.println("Stock alto: " + porcentajeAltos + "%");

            System.out.println("\nClasificación final: " + clasificacionFinal);

            //Consulta para repetir el programa.
            System.out.println("\n¿Desea realizar otra operación? (S/N)");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}