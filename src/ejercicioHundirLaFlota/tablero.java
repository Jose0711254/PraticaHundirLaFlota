package ejercicioHundirLaFlota;

public class tablero {
    public static int[][] crearTableroBarcos(int filas, int columnas) {
        int[][] tablero = new int[filas][columnas];

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                tablero[f][c] = -1;
            }
        }

        return tablero;
    }

    public static char[][] crearTableroDisparos(int filas, int columnas) {
        char[][] tablero = new char[filas][columnas];

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                tablero[f][c] = '.'; // no disparado
            }
        }

        return tablero;
    }

    public static void mostrarTableroDisparos(char[][] tableroDisparos) {
        int filas = tableroDisparos.length;
        int columnas = tableroDisparos[0].length;

        // Aquí se imprimin las filas con índice a la izquierda
        for (int f = 0; f < filas; f++) {
            System.out.print(f + " "); // número de fila
            for (int c = 0; c < columnas; c++) {
                System.out.print(tableroDisparos[f][c] + " ");
            }
            System.out.println();
        }

        // Aquí se imprimen las letras de columnas debajo
        System.out.print("  "); // Se pone un espacio para alinear con los números de fila
        for (int c = 0; c < columnas; c++) {
            char letra = (char) ('A' + c);
            System.out.print(letra + " ");
        }
        System.out.println();
    }

    public static void mostrarTableroConBarcos(int[][] tableroBarcos, char[][] tableroDisparosCPU) {
        int filas = tableroBarcos.length;
        int columnas = tableroBarcos[0].length;

        // Recorremos fila a fila
        for (int f = 0; f < filas; f++) {
            System.out.print(f + " "); // número de fila

            for (int c = 0; c < columnas; c++) {
                int idBarco = tableroBarcos[f][c];
                char disparo = tableroDisparosCPU[f][c];

                char simbolo;

                if (idBarco == -1) {
                    // Es agua
                    if (disparo == '.') {
                        simbolo = '.';
                    } else if (disparo == '~') {
                        simbolo = '~';
                    } else {
                        // En teoría no debería haber T/H en agua, pero por seguridad:
                        simbolo = disparo;
                    }
                } else {
                    // Hay barco
                    if (disparo == '.') {
                        // Barco sin disparo: mostramos su ID (un solo dígito normalmente)
                        // Convertimos el id a carácter para mostrarlo tal cual.
                        // Si quisieras que se vea como número, puedes usar print de int directamente.
                        System.out.print(idBarco + " ");
                        continue;
                    } else if (disparo == 'T') {
                        simbolo = 'T';
                    } else if (disparo == 'H') {
                        simbolo = 'H';
                    } else if (disparo == '~') {
                        // Esto no debería pasar (disparo al agua donde hay barco),
                        // pero por si acaso mostramos el id del barco.
                        System.out.print(idBarco + " ");
                        continue;
                    } else {
                        // Cualquier otro caso raro, mostramos el id del barco.
                        System.out.print(idBarco + " ");
                        continue;
                    }
                }

                System.out.print(simbolo + " ");
            }

            System.out.println();
        }

        // Aquí se muestran las letras de columnas abajo
        System.out.print("  ");
        for (int c = 0; c < columnas; c++) {
            char letra = (char) ('A' + c);
            System.out.print(letra + " ");
        }
        System.out.println();
    }

    public static boolean esCoordenadaValida(int fila, int columna, int filas, int columnas) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }
}

