package ejercicioHundirLaFlota;

import java.util.Random;

public class barcos {


    public static void colocarBarcosAleatorios(int[][] tableroBarcos, int[] tamanosBarcos) {
        Random random = new Random();
        int numFilas = tableroBarcos.length;
        int numColumnas = tableroBarcos[0].length;

        for (int idBarco = 0; idBarco < tamanosBarcos.length; idBarco++) {
            int tamano = tamanosBarcos[idBarco];
            boolean colocado = false;

            // Se repite hasta encontrar una posición válida
            while (!colocado) {
                boolean horizontal = random.nextBoolean();
                int fila = random.nextInt(numFilas);
                int columna = random.nextInt(numColumnas);

                if (sePuedeColocarBarco(tableroBarcos, fila, columna, tamano, horizontal)) {
                    colocarBarco(tableroBarcos, fila, columna, tamano, horizontal, idBarco);
                    colocado = true;
                }
            }
        }
    }

    public static boolean sePuedeColocarBarco(int[][] tablero, int fila, int columna, int tamano, boolean horizontal) {
        int numFilas = tablero.length;
        int numColumnas = tablero[0].length;

        if (horizontal) {
            // Aquí se comprueba que no se salga del límite (por la derecha)
            if (columna + tamano > numColumnas) {
                return false;
            }
            // Aquí se comprueba que todas las celdas están libres (-1)
            for (int c = columna; c < columna + tamano; c++) {
                if (tablero[fila][c] != -1) {
                    return false;
                }
            }
        } else {
            // Vertical: Aquí se comprueba que no se sale por abajo
            if (fila + tamano > numFilas) {
                return false;
            }
            // Aquí se comprueba que todas las celdas están libres (-1)
            for (int f = fila; f < fila + tamano; f++) {
                if (tablero[f][columna] != -1) {
                    return false;
                }
            }
        }

        return true;
    }


    public static void colocarBarco(int[][] tablero, int fila, int columna, int tamano, boolean horizontal, int idBarco) {
        if (horizontal) {
            for (int c = columna; c < columna + tamano; c++) {
                tablero[fila][c] = idBarco;
            }
        } else {
            for (int f = fila; f < fila + tamano; f++) {
                tablero[f][columna] = idBarco;
            }
        }
    }


    public static boolean todosHundidos(int[] impactos, int[] tamanosBarcos) {
        if (impactos.length != tamanosBarcos.length) {
            // Si no coinciden, se asume que no han sido todos hundidos
            return false;
        }

        for (int i = 0; i < tamanosBarcos.length; i++) {
            if (impactos[i] < tamanosBarcos[i]) {
                // Si algún barco tiene menos impactos que su tamaño, sigue vivo
                return false;
            }
        }

        return true;
    }
}
