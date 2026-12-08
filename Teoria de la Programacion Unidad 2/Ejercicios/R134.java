//Programa para administrar los niveles alcanzados por los participantes en grupos de 15 personas.
import java.util.Scanner;

public class R134 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Declaración de variables.
        int cantidad, nivel, mayor, menor, grupo, grupos, j;
        int intentosT, intentosF, nivelesT;
        int nivelesG = 0, intentosG = 0, intentosTg = 0, intentosFg = 0;
        int participantesGrupo;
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
            menorG = 100;
            nivelesG = 0;
            intentosG = 0;
            intentosTg = 0;
            intentosFg = 0;
            bajosG = 0;
            mediosG = 0;
            altosG = 0;

            //Entrada de datos: Cantidad de participantes a procesar.
            System.out.println("Ingrese la cantidad de participantes:");
            cantidad = sc.nextInt();

            //Bucle en caso de incumplir con el límite de participantes.
            while (cantidad <= 0) {
                System.out.println("Cantidad incorrecta. Intente nuevamente:");
                cantidad = sc.nextInt();
            }

            //Cálculo de la cantidad de grupos a procesar.
            grupos = cantidad / 15;

            //Condición en caso de que la cantidad de participantes no sea divisible para 15.
            if (cantidad % 15 != 0) {
                grupos++;
            }

            //Bucle para procesar los grupos.
            for (grupo = 1; grupo <= grupos; grupo++) {

                //Inicialización de variables por grupo.
                nivelesT = 0;
                intentosF = 0;
                intentosT = 0;
                mayor = 0;
                menor = 100;
                bajos = 0;
                medios = 0;
                altos = 0;

                participantesGrupo = 15;

                //Condición para procesar el último grupo en caso de que la cantidad de participantes no sea divisible para 15.
                if (grupo == grupos && cantidad % 15 != 0) {
                    participantesGrupo = cantidad % 15;
                }

                //Proceso para solicitar la información a cada participante del grupo.
                System.out.println("Grupo: " + grupo);

                for (j = 1; j <= participantesGrupo; j++) {

                    System.out.println("Participante: " + j);
                    System.out.println("Ingrese el nivel alcanzado (0-100):");
                    nivel = sc.nextInt();

                    //Bucle en caso de no cumplir el límite de puntos.
                    while (nivel < 0 || nivel > 100) {
                        System.out.println("Nivel no válido. Intente nuevamente:");
                        nivel = sc.nextInt();

                        //Aquí se suma la cantidad de intentos incorrectos.
                        intentosF++;
                        intentosG++;
                        intentosFg++;
                    }

                    //Aquí se suma la cantidad de intentos válidos.
                    intentosT++;
                    intentosTg++;

                    //Proceso: Cálculo del total de puntos por grupo.
                    nivelesT = nivelesT + nivel;
                    nivelesG = nivelesG + nivel;

                    //Proceso: Identificación del mayor y menor nivel introducido.
                    if (nivel > mayor) {
                        mayor = nivel;
                    }

                    if (nivel < menor) {
                        menor = nivel;
                    }

                    //Identificación del mayor y menor nivel general.
                    if (nivel > mayorG) {
                        mayorG = nivel;
                    }

                    if (nivel < menorG) {
                        menorG = nivel;
                    }

                    //Clasificación mediante condiciones simples, dobles y anidadas.
                    if (nivel <= 60) {
                        tipo = 1;

                        //Decisión anidada.
                        if (nivel <= 30) {
                            detalle = "Nivel muy bajo";
                        } else {
                            detalle = "Nivel bajo";
                        }

                    } else {
                        //Condición doble y decisión anidada.
                        if (nivel <= 80) {
                            tipo = 2;

                            if (nivel <= 70) {
                                detalle = "Nivel medio";
                            } else {
                                detalle = "Nivel medio alto";
                            }

                        } else {
                            tipo = 3;

                            if (nivel <= 90) {
                                detalle = "Nivel alto";
                            } else {
                                detalle = "Nivel excelente";
                            }
                        }
                    }

                    //Condición múltiple: clasificación de los niveles alcanzados.
                    switch (tipo) {

                        case 1:
                            clasificacion = "Nivel bajo";
                            bajos++;
                            bajosG++;
                            break;

                        case 2:
                            clasificacion = "Nivel medio";
                            medios++;
                            mediosG++;
                            break;

                        default:
                            clasificacion = "Nivel alto";
                            altos++;
                            altosG++;
                            break;
                    }

                    //Presentación de la clasificación de cada participante.
                    System.out.println("Clasificación: " + clasificacion);
                    System.out.println("Detalle: " + detalle);
                }

                //Cálculo del promedio de puntos por grupo.
                promedio = (float) nivelesT / participantesGrupo;

                //Informe por grupo.
                System.out.println("\n------ INFORME DEL GRUPO ------");
                System.out.println("Grupo: " + grupo);
                System.out.println("Participantes procesados: " + participantesGrupo);
                System.out.println("Total de puntos: " + nivelesT);
                System.out.println("Promedio de puntos: " + promedio);
                System.out.println("Menor nivel: " + menor);
                System.out.println("Mayor nivel: " + mayor);
                System.out.println("Registros válidos: " + intentosT);
                System.out.println("Registros rechazados: " + intentosF);
                System.out.println("Intentos en total: " + (intentosT + intentosF));
                System.out.println("Niveles bajos: " + bajos);
                System.out.println("Niveles medios: " + medios);
                System.out.println("Niveles altos: " + altos);
            }

            //Determinación de la clasificación final.
            if (bajosG > mediosG && bajosG > altosG) {
                clasificacionFinal = "Nivel bajo";
            } else {
                if (mediosG > bajosG && mediosG > altosG) {
                    clasificacionFinal = "Nivel medio";
                } else {
                    if (altosG > bajosG && altosG > mediosG) {
                        clasificacionFinal = "Nivel alto";
                    } else {
                        clasificacionFinal = "Empate entre clasificaciones";
                    }
                }
            }

            //Informe general.
            System.out.println("\n------- INFORME GENERAL ------");
            System.out.println("Número de grupos procesados: " + grupos);
            System.out.println("Número de participantes procesados: " + cantidad);
            System.out.println("Total de puntos: " + nivelesG);
            System.out.println("Total de registros rechazados: " + intentosG);
            System.out.println("Registros válidos: " + intentosTg);
            System.out.println("Registros fallidos: " + intentosFg);
            System.out.println("Mayor nivel: " + mayorG);
            System.out.println("Menor nivel: " + menorG);
            System.out.println("Promedio general: " + ((float) nivelesG / cantidad));
            System.out.println("Total de niveles bajos: " + bajosG);
            System.out.println("Total de niveles medios: " + mediosG);
            System.out.println("Total de niveles altos: " + altosG);
            System.out.println("Clasificación final: " + clasificacionFinal);

            System.out.println("\n¿Desea repetir el programa? S/N");
            respuesta = sc.next().charAt(0);

        } while (respuesta == 'S' || respuesta == 's');

        sc.close();
    }
}