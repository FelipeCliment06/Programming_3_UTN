package Ej_2.Modelo.Implementaciones;


import Ej_2.Modelo.Enum.EstadoTarea;
import Ej_2.Modelo.Interfaces.Itareas;

public class Tarea implements Itareas {
    private String descripcion;
    private EstadoTarea estadoTarea;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.estadoTarea = EstadoTarea.pendiente;
    }

    @Override
    public String getdescricion() {
        return descripcion;
    }

    @Override
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public EstadoTarea getEstadoTarea() {
        return estadoTarea;
    }

    @Override
    public void setEstadoTarea(EstadoTarea estadoTarea) {
        this.estadoTarea = estadoTarea;
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "descripcion='" + descripcion + '\'' +
                ", estadoTarea=" + estadoTarea +
                '}';
    }

    @Override
    public void realizarTarea(){
        this.estadoTarea=EstadoTarea.realizada;
    }
}
