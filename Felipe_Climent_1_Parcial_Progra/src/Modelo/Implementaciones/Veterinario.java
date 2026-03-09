package Modelo.Implementaciones;

import java.util.Objects;

public class Veterinario {
    private int id;
    private String nombre;
    private String matricula;
    private String especialidad;

    public Veterinario(int id, String nombre, String matricula, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.especialidad = especialidad;
    }

    public Veterinario(String nombre, String matricula, String especialidad) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.especialidad = especialidad;
    }

    public Veterinario() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Veterinario that = (Veterinario) o;
        return id == that.id && Objects.equals(nombre, that.nombre) && Objects.equals(matricula, that.matricula) && Objects.equals(especialidad, that.especialidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, matricula, especialidad);
    }

    @Override
    public String toString() {
        return "Veterinario{" +
                "id=" + id +
                ", nombre_completo='" + nombre + '\'' +
                ", matricula='" + matricula + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
