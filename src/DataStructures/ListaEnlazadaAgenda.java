package DataStructures;

import model.Contacto;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * ListaEnlazadaAgenda es una estructura de datos que implementa una lista enlazada
 * para almacenar contactos de tipo Contacto. Proporciona operaciones para agregar,
 * eliminar, verificar, y recuperar contactos, así como iterar sobre ellos.
 */
public class ListaEnlazadaAgenda {
    private Nodo cabeza;
    private Nodo cola;
    private int size;

    /**
     * Agrega un nuevo contacto al final de la lista enlazada.
     * Si la lista está vacía, el contacto se convierte en el primer elemento.
     *
     * @param c el contacto a agregar. No puede ser nulo.
     * @throws IllegalArgumentException si el contacto proporcionado es nulo.
     */
    public void agregarAlFinal(Contacto c) {
        if (c == null) throw new IllegalArgumentException("El contacto no puede ser nulo.");
        Nodo nuevo = new Nodo(c);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        size++;
    }

    /**
     * Elimina un contacto de la lista enlazada, basado en su nombre.
     * Si hay un contacto cuyo nombre coincide con el proporcionado (ignorando mayúsculas
     * o minúsculas), se elimina de la lista.
     *
     * @param nombre el nombre del contacto a eliminar. No puede ser nulo ni vacío.
     * @return true si el contacto fue encontrado y eliminado, false si no se encontró
     *         ningún contacto con el nombre proporcionado.
     * @throws IllegalArgumentException si el nombre proporcionado es nulo o vacío.
     */
    public boolean eliminarPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre inválido.");
        String objetivo = nombre.trim();

        Nodo act = cabeza, ant = null;
        while (act != null) {
            if (act.dato.getNombre().equalsIgnoreCase(objetivo)) {
                if (ant == null) {
                    cabeza = act.siguiente;
                    if (act == cola) cola = null;
                } else {
                    ant.siguiente = act.siguiente;
                    if (act == cola) cola = ant;
                }
                size--;
                return true;
            }
            ant = act; act = act.siguiente;
        }
        return false;
    }

    /**
     * Obtains all the contacts stored in the linked list.
     * The resulting list contains the contacts in the same order as they appear in the linked list.
     *
     * @return an unmodifiable list of all contacts in the linked list. If the list is empty, the returned list is also empty.
     */
    public List<Contacto> obtenerTodos() {
        List<Contacto> out = new ArrayList<>(size);
        Nodo act = cabeza;
        while (act != null) {
            out.add(act.dato);
            act = act.siguiente;
        }
        return List.copyOf(out);
    }

    /**
     * Iterates through each contact in the linked list and performs the specified action on each contact.
     *
     * @param action the action to be performed on each contact. Cannot be null.
     *               The action is a {@code Consumer} that accepts a {@code Contacto} object.
     * @throws NullPointerException if the given {@code action} is null.
     */
    public void forEach(Consumer<Contacto> action) {
        Nodo act = cabeza;
        while (act != null) {
            action.accept(act.dato);
            act = act.siguiente;
        }
    }

    /**
     * Obtains the total number of elements in the linked list.
     *
     * @return the size of the linked list as an integer.
     */
    public int tamaño() { return size; }
    public boolean estaVacia() { return size == 0; }

    public boolean contieneNombre(String nombre) {
        if (nombre == null) return false;
        String objetivo = nombre.trim();
        Nodo act = cabeza;
        while (act != null) {
            if (act.dato.getNombre().equalsIgnoreCase(objetivo)) return true;
            act = act.siguiente;
        }
        return false;
    }
}
