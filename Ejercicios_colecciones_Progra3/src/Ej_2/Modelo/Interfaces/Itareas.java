package Ej_2.Modelo.Interfaces;

import Ej_2.Modelo.Enum.EstadoTarea;

public interface Itareas {
    public void setDescripcion(String descripcion);
    public String getdescricion();
    public EstadoTarea getEstadoTarea();
    public void setEstadoTarea(EstadoTarea estadoTarea);
    public void realizarTarea();
}
