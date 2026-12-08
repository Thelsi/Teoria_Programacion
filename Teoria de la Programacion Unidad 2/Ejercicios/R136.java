//Programa para administrar los promedios académicos de los estudiantes en grupos de 15 personas.
import java.util.Scanner;

public class R136 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, promedio, mayor, menor, grupo, grupos, j;
        int intentosT, intentosF, promediosT;
        int promediosG = 0, intentosG = 0, intentosTg = 0, intentosFg = 0;
        int estudiantesGrupo;
        int mayorG, menorG;
        int tipo, bajos, medios, altos;
        int bajosG = 0, mediosG = 0, altosG = 0;
        float promedioG;
        char respuesta;
        String clasificacion, detalle, clasificacionFinal;

        //Proceso: Bucle para ejecutar el programa las veces que se requieran.
        do {

            //Inicialización de variables para el informe general.
            mayorG = 0;
            menorG = 100;
            promediosG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Entrada de datos: Cantidad de estudiantes a procesar.
            System.out.println("Ingrese la cantidad de estudiantes:");
            cantidad = sc.nextInt();

            //Bucle en caso de incumplir con el límite de estudiantes.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;

            //Condición en caso de que la cantidad de estudiantes no sea divisible para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de variables por grupo.
                promediosT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 100;
                bajos = 0;
                medios = 0;
                altos = 0;

                estudiantesGrupo = 15;

                //Condición para procesar el último grupo en caso de que la cantidad de estudiantes no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    estudiantesGrupo = cantidad % 15;
                }

                //Proceso para solicitar la información a cada estudiante del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= estudiantesGrupo; j++) {

                    System.out.println("Estudiante: " + j);
                    System.out.println("Ingrese el promedio obtenido (0-100):");
                    promedio = sc.nextInt();

                    //Bucle en caso de no cumplir el límite de puntos.
                    while (promedio < 0 || promedio > 100) {
                        System.out.println("Promedio no válido. Intente nuevamente:");
                        promedio = sc.nextInt();

                        //Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }

                    //Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;

                    //Proceso: Cálculo del total de promedios por grupo.
                    promediosT = promediosT + promedio;
                    promediosG = promediosG + promedio;

                    //Proceso: Identificación del mayor y menor promedio introducido.
                    if (promedio > mayor) {
                        mayor = promedio;
                    }

                    if (promedio < menor) {
                        menor = promedio;
                    }

                    //Identificación del mayor y menor promedio general.
                    if (promedio > mayorG) {
                        mayorG = promedio;
                    }

                    if (promedio < menorG) {
                        menorG = promedio;
                    }

                    //Clasificación mediante condiciones simples, dobles y anidadas.
                    if (promedio <= 60) {
                        tipo = 1;

                        //Decisión anidada.
                        if (promedio <= 30) {
                            detalle = "Rendimiento muy bajo";
                        } else {
                            detalle = "Rendimiento bajo";
                        }

                    } else {
                        //Condición doble y decisión anidada.
                        if (promedio <= 80) {
                            tipo = 2;

                            if (promedio <= 70) {
                                detalle = "Rendimiento medio";
                            } else {
                                detalle = "Rendimiento medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (promedio <= 90) {
                                detalle = "Rendimiento alto";
                            } else {
                                detalle = "Rendimiento excelente";
                            }
                        }
                    }

                    //Condición múltiple: clasificación de los promedios académicos.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Rendimiento bajo";
                            bajos++;
                            bajosG++;
                            break;

                        case 2:
                            clasificacion = "Rendimiento medio";
                            medios++;
                            mediosG++;
                            break;

                        default:
                            clasificacion = "Rendimiento alto";
                            altos++;
                            altosG++;
                            break;
                    }

                    //Presentación de la clasificación de cada estudiante.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio general de calificaciones por grupo.
                promedioG = (float) promediosT / estudiantesGrupo;

                //Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Estudiantes procesados: " + estudiantesGrupo);
                System.out.println("Total de puntos: " + promediosT);
                System.out.println("Promedio del grupo: " + promedioG);
                System.out.println("Menor promedio: " + menor);
                System.out.println("Mayor promedio: " + mayor);
                System.out.println("Registros válidos: " + intentosT);
                System.out.println("Registros rechazados: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Rendimientos bajos: " + bajos);
                System.out.println("Rendimientos medios: " + medios);
                System.out.println("Rendimientos altos: " + altos);
            }

            //Determinación de la clasificación final.
            if (bajosG > mediosG && bajosG > altosG) {
                clasificacionFinal = "Rendimiento bajo";
            } else {
                if (mediosG > bajosG && mediosG > altosG) {
                    clasificacionFinal = "Rendimiento medio";
                } else {
                    if (altosG > bajosG && altosG > mediosG) {
                        clasificacionFinal = "Rendimiento alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de estudiantes procesados: " + cantidad);
            System.out.println("Total de puntos: " + promediosG);
            System.out.println("Total de registros rechazados: " + intentosG);
            System.out.println("Registros válidos: " + intentosTg);
            System.out.println("Registros fallidos: " + intentosFg);
            System.out.println("Mayor promedio: " + mayorG);
            System.out.println("Menor promedio: " + menorG);
            System.out.println("Promedio general: " + ((float) promediosG / cantidad));
            System.out.println("Total de rendimientos bajos: " + bajosG);
            System.out.println("Total de rendimientos medios: " + mediosG);
            System.out.println("Total de rendimientos altos: " + altosG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}