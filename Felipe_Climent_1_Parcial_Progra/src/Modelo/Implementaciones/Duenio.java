package Modelo.Implementaciones;

import java.util.Objects;

public class Duenio {
    private int id;
    private String nombre_completo;
    private String dni;
    private String telefono;

    public Duenio(int id, String nombre_completo, String dni, String telefono) {
        this.id = id;
        this.nombre_completo = nombre_completo;
        this.dni = dni;
        this.telefono = telefono;
    }

    public Duenio(String nombre_completo, String dni, String telefono) {
        this.nombre_completo = nombre_completo;
        this.dni = dni;
        this.telefono = telefono;
    }

    public Duenio() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Duenio duenio = (Duenio) o;
        return id == duenio.id && Objects.equals(nombre_completo, duenio.nombre_completo) && Objects.equals(dni, duenio.dni) && Objects.equals(telefono, duenio.telefono);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre_completo, dni, telefono);
    }

    @Override
    public String toString() {
        return "Duenio{" +
                "id=" + id +
                ", nombre_completo='" + nombre_completo + '\'' +
                ", dni='" + dni + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
