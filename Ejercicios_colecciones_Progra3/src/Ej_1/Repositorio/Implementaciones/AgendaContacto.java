package Ej_1.Repositorio.Implementaciones;

import Ej_1.Modelo.Implementaciones.Contacto;
import Ej_1.Modelo.Interfaces.Icontacto;
import Ej_1.Repositorio.Interfaces.IAgenda;

import java.util.HashMap;
import java.util.TreeMap;


public class AgendaContacto implements IAgenda {

    private TreeMap<String,Contacto> agenda;

    public AgendaContacto() {
        this.agenda = new TreeMap<>();
    }

    @Override
    public void agregarContacto(Contacto contacto) {
        if (!agenda.containsKey(contacto.getNombre())){
            agenda.put(contacto.getNombre(), contacto);
        }

    }

    @Override
    public void buscarXnombre(String nombre) {

        for (Contacto contacto: agenda.values()){
            if(contacto.getNombre().equals(nombre)){
                System.out.println("Buscado"+ contacto.toString());
            }
        }

    }

    @Override
    public void modificarNum(Contacto contacto,String num) {
        for (Contacto contacto1: agenda.values()){
            if (contacto==contacto1){
                contacto.setNumero(num);
            }
        }

    }

    @Override
    public void eliminarContacto(Contacto contacto) {
        agenda.remove(contacto.getNombre());

    }

    @Override
    public void listarContactos() {

        for (Contacto contacto: agenda.values()){
            System.out.println(contacto.toString());
        }

    }
}
