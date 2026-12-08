//Programa para administrar los saldos de diferentes clientes.
import java.util.Scanner;

public class R139 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, grupo, grupos, j;
        int validos, rechazados, clientesGrupo;
        int validosG, rechazadosG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        float saldo, mayor, menor;
        float totalGrupo, totalGeneral;
        float promedioGrupo, promedioGeneral;
        float porcentajeBajos, porcentajeMedios, porcentajeAltos;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        do {

            //Inicialización de acumuladores generales.
            mayor = 0;
            menor = 10000;
            totalGeneral = 0;
            validos = 0;
            rechazados = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Ingreso de la cantidad de clientes.
            System.out.println("Ingrese la cantidad de clientes:");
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

                clientesGrupo = 15;

                if (grupo == grupos && cantidad % 15 != 0) {
                    clientesGrupo = cantidad % 15;
                }

                //Procesamiento de cada cliente.
                for (j = 1; j <= clientesGrupo; j++) {

                    System.out.println("\nGrupo " + grupo + " - Cliente " + j);
                    System.out.println("Ingrese el saldo ($0 - $10000):");
                    saldo = sc.nextFloat();

                    //Validación de los datos ingresados.
                    while (saldo < 0 || saldo > 10000) {
                        System.out.println("Valor inválido. Ingrese nuevamente:");
                        saldo = sc.nextFloat();
                        rechazados++;
                        rechazadosG++;
                    }

                    validos++;
                    validosG++;

                    //Acumulación de valores.
                    totalGrupo += saldo;
                    totalGeneral += saldo;

                    //Determinación del mayor y menor valor.
                    if (saldo > mayor) {
                        mayor = saldo;
                    }

                    if (saldo < menor) {
                        menor = saldo;
                    }

                    //Clasificación mediante condiciones anidadas.
                    if (saldo <= 3000) {
                        tipo = 1;

                        if (saldo <= 1000) {
                            detalle = "Saldo muy bajo";
                        } else {
                            if (saldo <= 2000) {
                                detalle = "Saldo bajo";
                            } else {
                                detalle = "Saldo moderado";
                            }
                        }

                    } else {
                        if (saldo <= 7000) {
                            tipo = 2;

                            if (saldo <= 5000) {
                                detalle = "Saldo medio";
                            } else {
                                detalle = "Saldo medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (saldo <= 8500) {
                                detalle = "Saldo alto";
                            } else {
                                detalle = "Saldo excelente";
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
                promedioGrupo = totalGrupo / clientesGrupo;

                //Informe parcial del grupo.
                System.out.println("\n--- INFORME DEL GRUPO " + grupo + " ---");
                System.out.println("Clientes procesados: " + clientesGrupo);
                System.out.println("Registros válidos: " + validosG);
                System.out.println("Intentos rechazados: " + rechazadosG);
                System.out.println("Total de saldos: $" + totalGrupo);
                System.out.println("Promedio de saldos: $" + promedioGrupo);
                System.out.println("Saldos bajos: " + bajos);
                System.out.println("Saldos medios: " + medios);
                System.out.println("Saldos altos: " + altos);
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
            System.out.println("Total de clientes procesados: " + validos);
            System.out.println("Registros válidos: " + validos);
            System.out.println("Intentos rechazados: " + rechazados);
            System.out.println("Total de saldos: $" + totalGeneral);
            System.out.println("Promedio general: $" + promedioGeneral);
            System.out.println("Mayor saldo: $" + mayor);
            System.out.println("Menor saldo: $" + menor);

            System.out.println("\n--- PORCENTAJES DE CLASIFICACIÓN ---");
            System.out.println("Saldos bajos: " + porcentajeBajos + "%");
            System.out.println("Saldos medios: " + porcentajeMedios + "%");
            System.out.println("Saldos altos: " + porcentajeAltos + "%");

            System.out.println("\nClasificación final: " + clasificacionFinal);

            //Consulta para repetir el programa.
            System.out.println("\n¿Desea realizar otra operación? (S/N)");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        System.out.println("Programa finalizado.");
        sc.close();
    }
}