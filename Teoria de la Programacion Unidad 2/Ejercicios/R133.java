//Programa para administrar los importes de facturas en grupos de 15 registros.
import java.util.Scanner;

public class R133 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, grupo, grupos, j;
        int intentosT, intentosF;
        int facturasGrupo;
        int mayorG, menorG;
        int tipo, bajas, medias, altas;
        int bajasG = 0, mediasG = 0, altasG = 0;
        int mayor, menor;
        int intentosG = 0, intentosTg = 0, intentosFg = 0;
        float importe, promedio;
        float importeT;
        float importeG = 0;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        //Proceso: Bucle para ejecutar el programa las veces que se requieran.
        do {

            //Inicialización de variables para el informe general.
            mayorG = 0;
            menorG = 10000;
            importeG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            bajasG = 0;
            mediasG = 0;
            altasG = 0;

            //Entrada de datos: Cantidad de facturas a procesar.
            System.out.println("Ingrese la cantidad de facturas:");
            cantidad = sc.nextInt();

            //Bucle en caso de incumplir con el límite de facturas.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;

            //Condición en caso de que la cantidad de facturas no sea divisible para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de variables por grupo.
                importeT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 10000;
                bajas = 0;
                medias = 0;
                altas = 0;

                facturasGrupo = 15;

                //Condición para procesar el último grupo en caso de que la cantidad de facturas no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    facturasGrupo = cantidad % 15;
                }

                //Proceso para solicitar la información de cada factura del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= facturasGrupo; j++) {

                    System.out.println("Factura: " + j);
                    System.out.println("Ingrese el importe en dólares:");
                    importe = sc.nextFloat();

                    //Bucle en caso de no cumplir el límite del importe.
                    while (importe < 1 || importe > 10000) {
                        System.out.println("Importe no válido. Intente nuevamente:");
                        importe = sc.nextFloat();

                        //Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }

                    //Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;

                    //Proceso: Cálculo del total de importes por grupo.
                    importeT = importeT + importe;
                    importeG = importeG + importe;

                    //Proceso: Identificación del mayor y menor importe introducido.
                    if (importe > mayor) {
                        mayor = (int) importe;
                    }

                    if (importe < menor) {
                        menor = (int) importe;
                    }

                    //Identificación del mayor y menor importe general.
                    if (importe > mayorG) {
                        mayorG = (int) importe;
                    }

                    if (importe < menorG) {
                        menorG = (int) importe;
                    }

                    //Clasificación mediante condiciones simples, dobles y anidadas.
                    if (importe <= 1000) {
                        tipo = 1;

                        //Decisión anidada.
                        if (importe <= 500) {
                            detalle = "Importe muy bajo";
                        } else {
                            detalle = "Importe bajo";
                        }

                    } else {
                        //Condición doble y decisión anidada.
                        if (importe <= 5000) {
                            tipo = 2;

                            if (importe <= 3000) {
                                detalle = "Importe medio";
                            } else {
                                detalle = "Importe medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (importe <= 7500) {
                                detalle = "Importe alto";
                            } else {
                                detalle = "Importe muy alto";
                            }
                        }
                    }

                    //Condición múltiple: clasificación de los importes.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Importe bajo";
                            bajas++;
                            bajasG++;
                            break;

                        case 2:
                            clasificacion = "Importe medio";
                            medias++;
                            mediasG++;
                            break;

                        default:
                            clasificacion = "Importe alto";
                            altas++;
                            altasG++;
                            break;
                    }

                    //Presentación de la clasificación de cada factura.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio de importes por grupo.
                promedio = importeT / facturasGrupo;

                //Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Facturas procesadas: " + facturasGrupo);
                System.out.println("Importe total: $" + importeT);
                System.out.println("Promedio de importes: $" + promedio);
                System.out.println("Menor importe: $" + menor);
                System.out.println("Mayor importe: $" + mayor);
                System.out.println("Registros válidos: " + intentosT);
                System.out.println("Registros rechazados: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Importes bajos: " + bajas);
                System.out.println("Importes medios: " + medias);
                System.out.println("Importes altos: " + altas);
            }

            //Determinación de la clasificación final.
            if (bajasG > mediasG && bajasG > altasG) {
                clasificacionFinal = "Importe bajo";
            } else {
                if (mediasG > bajasG && mediasG > altasG) {
                    clasificacionFinal = "Importe medio";
                } else {
                    if (altasG > bajasG && altasG > mediasG) {
                        clasificacionFinal = "Importe alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de facturas procesadas: " + cantidad);
            System.out.println("Total de importes: $" + importeG);
            System.out.println("Total de registros rechazados: " + intentosG);
            System.out.println("Registros válidos: " + intentosTg);
            System.out.println("Registros fallidos: " + intentosFg);
            System.out.println("Mayor importe: $" + mayorG);
            System.out.println("Menor importe: $" + menorG);
            System.out.println("Promedio general: $" + (importeG / cantidad));
            System.out.println("Total de importes bajos: " + bajasG);
            System.out.println("Total de importes medios: " + mediasG);
            System.out.println("Total de importes altos: " + altasG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}