package ejercicioHundirLaFlota;

import java.util.Scanner;

public class claseMain {
        public class Main {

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

                // TODO: Inicializar impactos
                for (int i = 0; i < numBarcos; i++) {
                    impactosJugador[i] = 0;
                    impactosCPU[i] = 0;
                }

                // Colocar barcos
                System.out.println("Colocando barcos del jugador...");
                // TODO
                barcos.colocarBarcosAleatorios(tableroBarcosJugador, tamanosBarcos);

                System.out.println("Colocando barcos de la CPU...");
                // TODO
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
                        // TODO
                        tablero.mostrarTableroConBarcos(tableroBarcosJugador, tableroDisparosCPU);

                        System.out.println("Tus disparos sobre la CPU:");
                        // TODO
                        tablero.mostrarTableroDisparos(tableroDisparosJugador);

                        // Pedir coordenada
                        String coord = sc.nextLine().trim().toUpperCase();

                        // TODO: Validar coordenada
                        int fila = utilidades.convertirFila(coord);
                        int columna = utilidades.convertirColumna(coord);

                        if (fila == -1 || columna == -1) {
                            System.out.println("Coordenada inválida. Pierdes el turno.");
                        } else if (!tablero.esCoordenadaValida(fila, columna, FILAS, COLUMNAS)) {
                            System.out.println("Coordenada fuera del tablero. Pierdes el turno.");
                        } else if (disparos.yaDisparado(tableroDisparosJugador, fila, columna)) {
                            System.out.println("Ya habías disparado ahí. Pierdes el turno.");
                        } else {
                            // TODO: procesar disparo
                            boolean hundido = disparos.procesarDisparo(
                                    fila,
                                    columna,
                                    tableroBarcosCPU,
                                    tableroDisparosJugador,
                                    impactosCPU,
                                    tamanosBarcos
                            );

                        }
                    }
                }
            }
        }
    }