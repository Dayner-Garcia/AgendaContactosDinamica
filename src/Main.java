import Utils.InputUtils;
import Utils.Validators;
import model.Contacto;
import service.AgendaService;
import service.LinkedListAgendaService;

/**
 * The Main class serves as the entry point for the agenda management application,
 * providing a text-based user interface to manage contacts. It allows users to
 * add, delete, and list contacts through the console interface.
 * The class uses an implementation of the AgendaService interface to perform agenda
 * operations, enabling separation of concerns and modularity. It implements a
 * menu-driven loop to facilitate user interaction until the user decides to exit.
 * The Main class interacts with the following components:
 * - AgendaService: Abstract interface for agenda-related operations.
 * - LinkedListAgendaService: Concrete implementation of AgendaService.
 * - InputUtils: Utility class used for user input handling.
 * - Validators: Utility class for validating and normalizing user input.
 * Responsibilities of Main:
 * 1. Display a menu with options for managing contacts.
 * 2. Execute the corresponding actions for each menu option (e.g., add, delete, list contacts).
 * 3. Interact with the user via console input and output.
 * 4. Ensure input validation and provide feedback for invalid inputs.
 */
public class Main {

    private static final AgendaService agenda = new LinkedListAgendaService();

    /**
     * Main method serving as the entry point for the application.
     * It provides a menu-driven interface for managing a contact agenda.
     * The user can choose to add, delete, or list contacts, or exit the program.
     *
     * @param args Command-line arguments passed to the application during execution.
     *             These arguments are not used in the program.
     */
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = InputUtils.readInt("Elige una opción: ");
            System.out.println();
            switch (opcion) {
                case 1 -> agregarContacto();
                case 2 -> eliminarContacto();
                case 3 -> listarContactos();
                case 0 -> System.out.println("Saliendo... ¡Hasta luego!");
                default -> System.out.println("Opción inválida.\n");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("===== AGENDA DE CONTACTOS =====");
        System.out.println("1. Agregar contacto");
        System.out.println("2. Eliminar contacto por nombre");
        System.out.println("3. Mostrar todos los contactos");
        System.out.println("0. Salir");
    }

    /**
     * Adds a new contact to the agenda. The method prompts the user to input the contact's
     * name, phone number, and email, validates the input, and ensures no duplicate contact
     * name exists in the agenda. If the data is valid, the contact is created and added
     * to the agenda.
     * The process involves the following steps:
     * 1. Repeatedly prompts the user for a name until a valid, normalized name that does not
     *    already exist in the agenda is entered.
     * 2. Repeatedly prompts the user for a phone number until a valid phone number is entered.
     *    The number must contain only valid digits and separators and have at least 7 digits.
     * 3. Repeatedly prompts the user for an email address until a valid email format is entered.
     * 4. Creates a new `Contacto` object using the provided details. Adds the contact to the agenda.
     * If an error occurs while creating or adding the contact (e.g., invalid data or a state issue),
     * the method catches the exception and displays the error message to the user.
     * User interaction occurs through the console, and appropriate validation feedback is provided
     * during the input process.
     */
    private static void agregarContacto() {
        String nombre;
        while (true) {
            nombre = Validators.normalizeName(InputUtils.readNonEmptyLine("Nombre: "));
            final String nombreFinal = nombre;
            boolean exists = agenda.listar().stream()
                    .anyMatch(c -> c.getNombre().equalsIgnoreCase(nombreFinal));
            if (exists) {
                System.out.println("Ya existe un contacto con ese nombre. Ingrese otro.");
                continue;
            }
            break;
        }

        String telefono;
        while (true) {
            telefono = InputUtils.readNonEmptyLine("Teléfono: ");
            if (Validators.isValidPhone(telefono)) break;
            System.out.println("Teléfono inválido. Use solo dígitos y separadores (+ - () espacio) y al menos 7 dígitos.");
        }

        String email;
        while (true) {
            email = InputUtils.readNonEmptyLine("Email: ");
            if (Validators.isValidEmail(email)) break;
            System.out.println("Email inválido. Ej: usuario@dominio.com");
        }

        try {
            Contacto c = new Contacto(nombre, telefono, email);
            agenda.agregar(c);
            System.out.println("Contacto agregado.\n");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.out.println("Error: " + ex.getMessage() + "\n");
        }
    }

    /**
     * Removes a contact from the agenda based on the name provided by the user.
     * The method prompts the user to enter the name of the contact to delete, normalizes
     * the input, and attempts to remove the corresponding contact using the agenda service.
     * If the contact is successfully removed, a confirmation message is displayed.
     * Otherwise, a message indicating that the contact was not found is shown.
     * The method interacts with the user via the console.
     */
    private static void eliminarContacto() {
        String nombre = Validators.normalizeName(InputUtils.readNonEmptyLine("Nombre a eliminar: "));
        boolean ok = agenda.eliminarPorNombre(nombre);
        System.out.println(ok ? "Contacto eliminado.\n" : "No se encontró el contacto.\n");
    }

    /**
     * Lists all contacts stored in the agenda and displays them in the console.
     * If the agenda is empty, a message indicating that the agenda is empty will be displayed.
     * Otherwise, the total number of contacts and their details will be printed one by one.
     * The method retrieves the list of contacts and the total count from the agenda service.
     * The output is formatted and displayed to the user via the console.
     */
    private static void listarContactos() {
        var contactos = agenda.listar();
        if (contactos.isEmpty()) {
            System.out.println("[Agenda vacía]\n");
            return;
        }
        System.out.println("---- Contactos (" + agenda.total() + ") ----");
        contactos.forEach(c -> System.out.println("- " + c));
        System.out.println();
    }
}