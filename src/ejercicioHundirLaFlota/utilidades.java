package ejercicioHundirLaFlota;

import java.util.Scanner;

public class utilidades {
    private static final Scanner sc = new Scanner(System.in);

    public static int numeroAleatorio(int min, int max) {
        if (min > max) {
            int tmp = min;
            min = max;
            max = tmp;
        }
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    public static int convertirFila(String coord) {
        if (coord == null || coord.length() < 2) {
            return -1;
        }

        String parteNumerica = coord.substring(1).trim();
        if (parteNumerica.isEmpty()) {
            return -1;
        }

        // Esto comprueba que todos los caracteres son dígitos
        for (int i = 0; i < parteNumerica.length(); i++) {
            if (!Character.isDigit(parteNumerica.charAt(i))) {
                return -1;
            }
        }

        try {
            int fila = Integer.parseInt(parteNumerica);
            if (fila < 0) {
                return -1;
            }
            return fila;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static int convertirColumna(String coord) {
        if (coord == null || coord.length() < 1) {
            return -1;
        }

        char letra = coord.charAt(0);
        if (Character.isLowerCase(letra)) {
            letra = Character.toUpperCase(letra);
        }

        if (letra < 'A' || letra > 'Z') {
            return -1;
        }

        return letra - 'A';
    }

    public static String leerLinea() {
        return sc.nextLine();
    }
}
