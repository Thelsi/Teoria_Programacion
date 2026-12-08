//Programa para administrar las entregas realizadas por los repartidores en grupos de 15 personas.
import java.util.Scanner;

public class R135 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, entregas, mayor, menor, grupo, grupos, j;
        int intentosT, intentosF, entregasT;
        int entregasG = 0, intentosG = 0, intentosTg = 0, intentosFg = 0;
        int repartidoresGrupo;
        int mayorG, menorG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        float promedio;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        //Proceso: Bucle para ejecutar el programa las veces que se requieran.
        do {

            //Inicialización de variables para el informe general.
            mayorG = 0;
            menorG = 500;
            entregasG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Entrada de datos: Cantidad de repartidores a procesar.
            System.out.println("Ingrese la cantidad de repartidores:");
            cantidad = sc.nextInt();

            //Bucle en caso de incumplir con el límite de repartidores.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;

            //Condición en caso de que la cantidad de repartidores no sea divisible para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de variables por grupo.
                entregasT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 500;
                bajos = 0;
                medios = 0;
                altos = 0;

                repartidoresGrupo = 15;

                //Condición para procesar el último grupo en caso de que la cantidad de repartidores no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    repartidoresGrupo = cantidad % 15;
                }

                //Proceso para solicitar la información a cada repartidor del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= repartidoresGrupo; j++) {

                    System.out.println("Repartidor: " + j);
                    System.out.println("Ingrese la cantidad de entregas realizadas:");
                    entregas = sc.nextInt();

                    //Bucle en caso de no cumplir el límite de entregas.
                    while (entregas < 0 || entregas > 500) {
                        System.out.println("Número de entregas no válido. Intente nuevamente:");
                        entregas = sc.nextInt();

                        //Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }

                    //Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;

                    //Proceso: Cálculo del total de entregas por grupo.
                    entregasT = entregasT + entregas;
                    entregasG = entregasG + entregas;

                    //Proceso: Identificación del mayor y menor número de entregas introducidas.
                    if (entregas > mayor) {
                        mayor = entregas;
                    }

                    if (entregas < menor) {
                        menor = entregas;
                    }

                    //Identificación del mayor y menor número de entregas general.
                    if (entregas > mayorG) {
                        mayorG = entregas;
                    }

                    if (entregas < menorG) {
                        menorG = entregas;
                    }

                    //Clasificación mediante condiciones simples, dobles y anidadas.
                    if (entregas <= 150) {
                        tipo = 1;

                        //Decisión anidada.
                        if (entregas <= 50) {
                            detalle = "Cumplimiento muy bajo";
                        } else {
                            detalle = "Cumplimiento bajo";
                        }

                    } else {
                        //Condición doble y decisión anidada.
                        if (entregas <= 350) {
                            tipo = 2;

                            if (entregas <= 250) {
                                detalle = "Cumplimiento medio";
                            } else {
                                detalle = "Cumplimiento medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (entregas <= 425) {
                                detalle = "Cumplimiento alto";
                            } else {
                                detalle = "Cumplimiento muy alto";
                            }
                        }
                    }

                    //Condición múltiple: clasificación de las entregas realizadas.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Cumplimiento bajo";
                            bajos++;
                            bajosG++;
                            break;

                        case 2:
                            clasificacion = "Cumplimiento medio";
                            medios++;
                            mediosG++;
                            break;

                        default:
                            clasificacion = "Cumplimiento alto";
                            altos++;
                            altosG++;
                            break;
                    }

                    //Presentación de la clasificación de cada repartidor.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio de entregas por grupo.
                promedio = (float) entregasT / repartidoresGrupo;

                //Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Repartidores procesados: " + repartidoresGrupo);
                System.out.println("Total de entregas: " + entregasT);
                System.out.println("Promedio de entregas: " + promedio);
                System.out.println("Menor número de entregas: " + menor);
                System.out.println("Mayor número de entregas: " + mayor);
                System.out.println("Registros válidos: " + intentosT);
                System.out.println("Registros rechazados: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Cumplimientos bajos: " + bajos);
                System.out.println("Cumplimientos medios: " + medios);
                System.out.println("Cumplimientos altos: " + altos);
            }

            //Determinación de la clasificación final.
            if (bajosG > mediosG && bajosG > altosG) {
                clasificacionFinal = "Cumplimiento bajo";
            } else {
                if (mediosG > bajosG && mediosG > altosG) {
                    clasificacionFinal = "Cumplimiento medio";
                } else {
                    if (altosG > bajosG && altosG > mediosG) {
                        clasificacionFinal = "Cumplimiento alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de repartidores procesados: " + cantidad);
            System.out.println("Total de entregas: " + entregasG);
            System.out.println("Total de registros rechazados: " + intentosG);
            System.out.println("Registros válidos: " + intentosTg);
            System.out.println("Registros fallidos: " + intentosFg);
            System.out.println("Mayor número de entregas: " + mayorG);
            System.out.println("Menor número de entregas: " + menorG);
            System.out.println("Promedio general: " + ((float) entregasG / cantidad));
            System.out.println("Total de cumplimientos bajos: " + bajosG);
            System.out.println("Total de cumplimientos medios: " + mediosG);
            System.out.println("Total de cumplimientos altos: " + altosG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}