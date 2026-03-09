package Model.Implementations;

import java.util.Objects;

public class Peluquero {
    private int id;
    private String nombre;
    private String especialidad;

    public Peluquero(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public Peluquero() {
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Peluquero peluquero = (Peluquero) o;
        return id == peluquero.id && Objects.equals(nombre, peluquero.nombre) && Objects.equals(especialidad, peluquero.especialidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, especialidad);
    }

    @Override
    public String toString() {
        return "Peluquero{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
