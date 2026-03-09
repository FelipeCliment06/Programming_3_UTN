package Ej_1.Main;

import Ej_1.Modelo.Implementaciones.Contacto;
import Ej_1.Repositorio.Implementaciones.AgendaContacto;

public class Main {
    public static void main(String[] args) {

        Contacto contacto1=new Contacto("SantiPuto","12345");
        Contacto contacto2=new Contacto("laucha","234413");
        Contacto contacto3=new Contacto("pela","1251");
        Contacto contacto4=new Contacto("Panadero","3256123");
        Contacto contacto5 =new Contacto("UberManija","326234");

        AgendaContacto agendaContacto=new AgendaContacto();

        agendaContacto.agregarContacto(contacto1);
        agendaContacto.agregarContacto(contacto2);
        agendaContacto.agregarContacto(contacto3);
        agendaContacto.agregarContacto(contacto4);
        agendaContacto.agregarContacto(contacto5);

        agendaContacto.buscarXnombre("pela");

        System.out.println(contacto1.toString());

        agendaContacto.modificarNum(contacto1,"987654");

        System.out.println("lista");
        agendaContacto.listarContactos();
        agendaContacto.eliminarContacto(contacto5);

        System.out.println("lista eliminando uberManija");
        agendaContacto.listarContactos();



    }

}
