package Utils;

import java.util.Scanner;

/**
 * Clase utilitaria para lectura segura de datos desde consola.
 * Proporciona métodos para leer enteros, cadenas y decimales.
 */
public class InputUtils {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Solicita al usuario un número entero, validando que el ingreso sea correcto.
     * @param prompt Mensaje a mostrar al usuario.
     * @return Número entero ingresado.
     */
    public static int readInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
        return value;
    }

    /**
     * Solicita al usuario una línea de texto.
     * @param prompt Mensaje a mostrar al usuario.
     * @return Cadena ingresada.
     */
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Solicita al usuario un número decimal (double), validando su formato.
     * @param prompt Mensaje a mostrar al usuario.
     * @return Número decimal ingresado.
     */
    public static double readDouble(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número decimal válido.");
            }
        }
        return value;
    }

    /**
     * Prompts the user to enter a non-empty line of text. If an empty or invalid input is provided,
     * the user is informed and prompted again until a valid non-empty string is entered.
     *
     * @param prompt The message displayed to the user, indicating what input is required.
     * @return A non-empty, trimmed string provided by the user.
     */
    public static String readNonEmptyLine(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s != null && !s.trim().isEmpty()) return s.trim();
            System.out.println("El valor no puede ser vacío.");
        }
    }

    /**
     * Prompts the user to provide a yes or no answer based on the provided prompt.
     * Continues to prompt until a valid response ('s', 'si', 'sí' for yes or 'n', 'no' for no) is entered.
     *
     * @param prompt The message displayed to the user, indicating the expected input.
     * @return true if the user responds with a yes-equivalent input; false if the user responds with a no-equivalent input.
     */
    public static boolean readYesNo(String prompt) {
        while (true) {
            String s = readLine(prompt + " (s/n): ").trim().toLowerCase();
            if (s.equals("s") || s.equals("si") || s.equals("sí")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Responda 's' o 'n'.");
        }
    }
}