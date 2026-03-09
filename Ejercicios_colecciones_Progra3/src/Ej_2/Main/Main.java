package Ej_2.Main;

import Ej_2.Modelo.Implementaciones.Tarea;
import Ej_2.Repositorio.Implementaciones.ListaTareas;

public class Main {
    public static void main(String[] args) {

        Tarea tarea=new Tarea("terminar ej progra");
        Tarea tarea1=new Tarea("terminar ej base");
        Tarea tarea2=new Tarea("terminar ej ingles");

        ListaTareas listaTareas=new ListaTareas();

        listaTareas.agregarTarea(tarea);
        listaTareas.agregarTarea(tarea1);
        listaTareas.agregarTarea(tarea2);

        listaTareas.mostrarTarea();

        listaTareas.terminarTarea(tarea);
        listaTareas.terminarTarea(tarea2);

        listaTareas.mostrarTarea();

        listaTareas.modificarDescripcion(tarea1,"terminar ej 7,8,9 base de datos");

        System.out.println(tarea1.toString());
    }
}