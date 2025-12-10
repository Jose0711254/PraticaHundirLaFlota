package ejercicioHundirLaFlota;

import java.sql.SQLOutput;
import java.util.Scanner;

public class claseMain {
            public static final int FILAS = 10;
            public static final int COLUMNAS = 10;

            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                int[] tamanosBarcos = {5, 4, 3, 3, 2};
                int numBarcos = tamanosBarcos.length;

                int[][] tableroBarcosJugador = tablero.crearTableroBarcos(FILAS, COLUMNAS);
                int[][] tableroBarcosCPU = tablero.crearTableroBarcos(FILAS, COLUMNAS);

                char[][] tableroDisparosJugador = tablero.crearTableroDisparos(FILAS, COLUMNAS);
                char[][] tableroDisparosCPU = tablero.crearTableroDisparos(FILAS, COLUMNAS);

                int[] impactosJugador = new int[numBarcos];
                int[] impactosCPU = new int[numBarcos];

                for (int i = 0; i < numBarcos; i++) {
                    impactosJugador[i] = 0;
                    impactosCPU[i] = 0;
                }
                System.out.println("\nColoque primero la columna (letras) y después las fila (números) \nIMPORTANTE: Sin separación entre línea y columna.");
                System.out.println("Ejemplo: A4, B6, 7C...");
                System.out.println("\n---------COMENCEMOS----------");
                System.out.println("                             ");
                System.out.println("Colocando barcos del jugador...");
                barcos.colocarBarcosAleatorios(tableroBarcosJugador, tamanosBarcos);

                System.out.println("Colocando barcos de la CPU...");
                barcos.colocarBarcosAleatorios(tableroBarcosCPU, tamanosBarcos);

                boolean finPartida = false;
                boolean turnoJugador = true;

                while (!finPartida) {
                    System.out.println();
                    System.out.println("=============================");
                    System.out.println("HUNDIR LA FLOTA - NUEVO TURNO");
                    System.out.println("=============================");

                    if (turnoJugador) {
                        System.out.println("Turno del JUGADOR");

                        System.out.println("Tu tablero (tus barcos):");
                        tablero.mostrarTableroConBarcos(tableroBarcosJugador, tableroDisparosCPU);

                        System.out.println("Tus disparos sobre la CPU:");
                        tablero.mostrarTableroDisparos(tableroDisparosJugador);

                        // Aquí se piden coordenadas
                        String coord = sc.nextLine().trim().toUpperCase();

                        int fila = utilidades.convertirFila(coord);
                        int columna = utilidades.convertirColumna(coord);

                        if (fila == -1 || columna == -1) {
                            System.out.println("Coordenada inválida. Pierdes el turno.");
                        } else if (!tablero.esCoordenadaValida(fila, columna, FILAS, COLUMNAS)) {
                            System.out.println("Coordenada fuera del tablero. Pierdes el turno.");
                        } else if (disparos.yaDisparado(tableroDisparosJugador, fila, columna)) {
                            System.out.println("Ya habías disparado ahí. Pierdes el turno.");
                        } else {
                            boolean hundido = disparos.procesarDisparo(
                                    fila,
                                    columna,
                                    tableroBarcosCPU,
                                    tableroDisparosJugador,
                                    impactosCPU,
                                    tamanosBarcos
                            );
                            if (hundido) {
                                System.out.println("¡Has hundido un barco enemigo!");
                            }
                        }

                        if (barcos.todosHundidos(impactosCPU, tamanosBarcos)) {
                            System.out.println("¡Has ganado! Hundiste todos los barcos de la CPU.");
                            finPartida = true;
                        }

                    } else {
                        System.out.println("Turno de la CPU");

                        int filaCPU = utilidades.numeroAleatorio(0, FILAS - 1);
                        int columnaCPU = utilidades.numeroAleatorio(0, COLUMNAS - 1);

                        while (disparos.yaDisparado(tableroDisparosCPU, filaCPU, columnaCPU)) {
                            filaCPU = utilidades.numeroAleatorio(0, FILAS - 1);
                            columnaCPU = utilidades.numeroAleatorio(0, COLUMNAS - 1);
                        }

                        System.out.println("La CPU dispara a (" + filaCPU + ", " + columnaCPU + ")");

                        boolean barcoHundidoJugador = disparos.procesarDisparo(
                                filaCPU,
                                columnaCPU,
                                tableroBarcosJugador,
                                tableroDisparosCPU,
                                impactosJugador,
                                tamanosBarcos
                        );

                        if (barcoHundidoJugador) {
                            System.out.println("La CPU te ha hundido un barco...");
                        }

                        if (barcos.todosHundidos(impactosJugador, tamanosBarcos)) {
                            System.out.println("Has perdido. La CPU ha hundido todos tus barcos.");
                            finPartida = true;
                        }
                    }

                    turnoJugador = !turnoJugador;
                }

                sc.close();
                System.out.println("Fin de la partida.");
            }
        }