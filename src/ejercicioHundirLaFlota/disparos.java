package ejercicioHundirLaFlota;

public class disparos {


    public static boolean yaDisparado(char[][] tableroDisparos, int fila, int columna) {
        return tableroDisparos[fila][columna] != '.';
    }

    public static boolean procesarDisparo(
            int fila,
            int columna,
            int[][] tableroBarcos,
            char[][] tableroDisparos,
            int[] impactosBarco,
            int[] tamanosBarco
    ) {
        int idBarco = tableroBarcos[fila][columna];

        // Caso 1: no hay barco ---> agua
        if (idBarco == -1) {
            tableroDisparos[fila][columna] = '~';
            return false;
        }

        // Caso 2: hay barco ---> actualizar impactos
        impactosBarco[idBarco]++;

        int impactos = impactosBarco[idBarco];
        int tamano = tamanosBarco[idBarco];

        // Si aún no está hundido ---> tocado
        if (impactos < tamano) {
            tableroDisparos[fila][columna] = 'T';
            return false;
        }

        // Si impactos == tamaño ---> barco hundido
        // Marcar todas las celdas de ese barco en el tablero de disparos como 'H'
        int numFilas = tableroBarcos.length;
        int numColumnas = tableroBarcos[0].length;

        for (int f = 0; f < numFilas; f++) {
            for (int c = 0; c < numColumnas; c++) {
                if (tableroBarcos[f][c] == idBarco) {
                    tableroDisparos[f][c] = 'H';
                }
            }
        }

        return true;
    }
}
