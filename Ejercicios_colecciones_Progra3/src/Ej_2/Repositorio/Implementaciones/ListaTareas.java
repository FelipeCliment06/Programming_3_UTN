package Ej_2.Repositorio.Implementaciones;

import Ej_2.Modelo.Implementaciones.Tarea;
import Ej_2.Repositorio.Interfaces.IListaTareas;

import java.util.LinkedList;

public class ListaTareas implements IListaTareas {

    private LinkedList<Tarea>tareaList;

    public ListaTareas() {
        this.tareaList = new LinkedList<>();
    }


    @Override
    public void agregarTarea(Tarea tarea) {
        tareaList.add(tarea);
    }

    @Override
    public void mostrarTarea() {
        for (Tarea tarea:tareaList){
            System.out.println(tarea.toString());
        }
    }

    @Override
    public void terminarTarea(Tarea tarea) {
        tarea.realizarTarea();

    }

    @Override
    public void modificarDescripcion(Tarea tarea,String des) {
        tarea.setDescripcion(des);
    }
}
