package Ej_2.Repositorio.Interfaces;

import Ej_2.Modelo.Implementaciones.Tarea;

public interface IListaTareas {
    public void agregarTarea(Tarea tarea);
    public void mostrarTarea();
    public void terminarTarea(Tarea tarea);
    public void modificarDescripcion(Tarea tarea,String des);
}
