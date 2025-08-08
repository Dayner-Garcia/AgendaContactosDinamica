package model;

import Utils.Validators;

import java.util.Objects;

public final class Contacto {
    private final String nombre;
    private final String telefono;
    private final String email;

    public Contacto(String nombre, String telefono, String email) {
        String n = Validators.normalizeName(nombre);
        if (n == null || n.isEmpty()) throw new IllegalArgumentException("El nombre no puede ser vacío.");

        if (!Validators.isValidPhone(telefono))
            throw new IllegalArgumentException("Teléfono inválido. Use solo dígitos y separadores (+ - () espacio) y al menos 7 dígitos.");

        if (!Validators.isValidEmail(email))
            throw new IllegalArgumentException("Email inválido.");

        this.nombre = n;
        this.telefono = telefono.trim();
        this.email = email.trim();
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contacto)) return false;
        Contacto c = (Contacto) o;
        return nombre.equalsIgnoreCase(c.nombre);
    }
    @Override public int hashCode() { return Objects.hash(nombre.toLowerCase()); }

    @Override public String toString() {
        return String.format("%s | %s | %s", nombre, telefono, email);
    }
}