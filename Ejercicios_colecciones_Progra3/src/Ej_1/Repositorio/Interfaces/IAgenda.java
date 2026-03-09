package Ej_1.Repositorio.Interfaces;

import Ej_1.Modelo.Implementaciones.Contacto;
import Ej_1.Modelo.Interfaces.Icontacto;

public interface IAgenda {
    public void agregarContacto(Contacto contacto);
    public void buscarXnombre(String nombre);
    public void modificarNum(Contacto contacto,String num);
    public void eliminarContacto(Contacto contacto);
    public void listarContactos();
}
