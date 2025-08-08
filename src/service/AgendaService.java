package service;

import model.Contacto;

import java.util.List;

public interface AgendaService {
    void agregar(Contacto contacto);
    boolean eliminarPorNombre(String nombre);
    List<Contacto> listar();
    int total();
}