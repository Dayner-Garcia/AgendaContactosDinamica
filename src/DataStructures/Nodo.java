package DataStructures;

import model.Contacto;

final class Nodo {
    final Contacto dato;
    Nodo siguiente;

    Nodo(Contacto dato) {
        this.dato = dato;
    }
}
