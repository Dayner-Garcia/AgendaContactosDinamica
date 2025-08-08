package service;

import DataStructures.ListaEnlazadaAgenda;
import model.Contacto;

import java.util.List;

public class LinkedListAgendaService implements AgendaService {
    private final ListaEnlazadaAgenda lista = new ListaEnlazadaAgenda();

    @Override
    public void agregar(Contacto contacto) {
        if (lista.contieneNombre(contacto.getNombre())) {
            throw new IllegalStateException("Ya existe un contacto con ese nombre.");
        }
        lista.agregarAlFinal(contacto);
    }

    @Override
    public boolean eliminarPorNombre(String nombre) {
        return lista.eliminarPorNombre(nombre);
    }

    @Override
    public List<Contacto> listar() {
        return lista.obtenerTodos();
    }

    @Override
    public int total() {
        return lista.tamaño();
    }
}