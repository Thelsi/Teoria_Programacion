//Programa para administrar las horas trabajadas de los trabajadores en grupos de 15 personas.
import java.util.Scanner;

public class R132 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, horas, mayor, menor, grupo, grupos, j;
        int intentosT, intentosF, horasT;
        int horasG = 0, intentosG = 0, intentosTg = 0, intentosFg = 0;
        int trabajadoresGrupo;
        int mayorG, menorG;
        int tipo, bajas, normales, altas;
        int bajasG = 0, normalesG = 0, altasG = 0;
        float promedio;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        //Proceso: Bucle para ejecutar el programa las veces que se requieran.
        do {

            //Inicialización de variables para el informe general.
            mayorG = 0;
            menorG = 240;
            horasG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            bajasG = 0;
            normalesG = 0;
            altasG = 0;

            //Entrada de datos: Cantidad de trabajadores a procesar.
            System.out.println("Ingrese la cantidad de trabajadores:");
            cantidad = sc.nextInt();

            //Bucle en caso de incumplir con el límite de trabajadores.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;

            //Condición en caso de que la cantidad de trabajadores no sea divisible para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de variables por grupo.
                horasT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 240;
                bajas = 0;
                normales = 0;
                altas = 0;

                trabajadoresGrupo = 15;

                //Condición para procesar el último grupo en caso de que la cantidad de trabajadores no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    trabajadoresGrupo = cantidad % 15;
                }

                //Proceso para solicitar la información a cada trabajador del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= trabajadoresGrupo; j++) {

                    System.out.println("Trabajador: " + j);
                    System.out.println("Ingrese la cantidad de horas trabajadas:");
                    horas = sc.nextInt();

                    //Bucle en caso de no cumplir el límite de horas.
                    while (horas < 0 || horas > 240) {
                        System.out.println("Número de horas no válido. Intente nuevamente:");
                        horas = sc.nextInt();

                        //Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }

                    //Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;

                    //Proceso: Cálculo del total de horas por grupo.
                    horasT = horasT + horas;
                    horasG = horasG + horas;

                    //Proceso: Identificación del mayor y menor número de horas introducidas.
                    if (horas > mayor) {
                        mayor = horas;
                    }

                    if (horas < menor) {
                        menor = horas;
                    }

                    //Identificación del mayor y menor número de horas general.
                    if (horas > mayorG) {
                        mayorG = horas;
                    }

                    if (horas < menorG) {
                        menorG = horas;
                    }

                    //Clasificación mediante condiciones simples, dobles y anidadas.
                    if (horas <= 80) {
                        tipo = 1;

                        //Decisión anidada.
                        if (horas <= 40) {
                            detalle = "Horas muy bajas";
                        } else {
                            detalle = "Horas bajas";
                        }

                    } else {
                        //Condición doble y decisión anidada.
                        if (horas <= 160) {
                            tipo = 2;

                            if (horas <= 120) {
                                detalle = "Horas normales";
                            } else {
                                detalle = "Horas normales prolongadas";
                            }

                        } else {
                            tipo = 3;

                            if (horas <= 200) {
                                detalle = "Horas altas";
                            } else {
                                detalle = "Horas muy altas";
                            }
                        }
                    }

                    //Condición múltiple: clasificación de las horas trabajadas.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Jornada baja";
                            bajas++;
                            bajasG++;
                            break;

                        case 2:
                            clasificacion = "Jornada normal";
                            normales++;
                            normalesG++;
                            break;

                        default:
                            clasificacion = "Jornada alta";
                            altas++;
                            altasG++;
                            break;
                    }

                    //Presentación de la clasificación de cada trabajador.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio de horas por grupo.
                promedio = (float) horasT / trabajadoresGrupo;

                //Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Trabajadores procesados: " + trabajadoresGrupo);
                System.out.println("Horas totales: " + horasT);
                System.out.println("Promedio de horas: " + promedio);
                System.out.println("Menor número de horas: " + menor);
                System.out.println("Mayor número de horas: " + mayor);
                System.out.println("Registros válidos: " + intentosT);
                System.out.println("Registros rechazados: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Jornadas bajas: " + bajas);
                System.out.println("Jornadas normales: " + normales);
                System.out.println("Jornadas altas: " + altas);
            }

            //Determinación de la clasificación final.
            if (bajasG > normalesG && bajasG > altasG) {
                clasificacionFinal = "Jornada baja";
            } else {
                if (normalesG > bajasG && normalesG > altasG) {
                    clasificacionFinal = "Jornada normal";
                } else {
                    if (altasG > bajasG && altasG > normalesG) {
                        clasificacionFinal = "Jornada alta";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de trabajadores procesados: " + cantidad);
            System.out.println("Total de horas: " + horasG);
            System.out.println("Total de registros rechazados: " + intentosG);
            System.out.println("Registros válidos: " + intentosTg);
            System.out.println("Registros fallidos: " + intentosFg);
            System.out.println("Mayor número de horas: " + mayorG);
            System.out.println("Menor número de horas: " + menorG);
            System.out.println("Promedio general: " + ((float) horasG / cantidad));
            System.out.println("Total de jornadas bajas: " + bajasG);
            System.out.println("Total de jornadas normales: " + normalesG);
            System.out.println("Total de jornadas altas: " + altasG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}
