package repositorio.implementaciones;

import exepciones.IdentificadorDuplicadoException;
import exepciones.ItemNotExist;
import modelo.implementaciones.Expansion;
import modelo.implementaciones.ItemBiblioteca;
import modelo.implementaciones.Juego;
import modelo.interfaces.Media;
import repositorio.interfaces.repositorio;

import java.util.*;

public class Biblioteca <T extends Media> implements repositorio<T> {

    private HashMap<UUID,T>Itemmap;

    public Biblioteca() {
        Itemmap = new HashMap<>();
    }


    @Override
    public void agregar(T item) throws IdentificadorDuplicadoException {
        if(Itemmap.containsKey(item.getIdUnico())){
            throw new IdentificadorDuplicadoException("el item ya esta en la lista");
        }else {
            Itemmap.put(item.getIdUnico(), item);
        }

    }

    @Override
    public void eliminar(UUID uuidE) throws ItemNotExist{
        if(Itemmap.containsKey(uuidE)){
            Itemmap.remove(uuidE);
        }
        throw new ItemNotExist("el item que se intenta eliminar no se encontro");
    }


    @Override
    public void mostrar() {

        for (T item: Itemmap.values()){
            if(item instanceof Juego){
                System.out.println(item.toString());
            } else if (item instanceof Expansion) {
                System.out.println(item.toString());
            }
        }

    }

    @Override
    public T buscarXid(UUID identificador) throws ItemNotExist{
        for (T item:Itemmap.values()){
            if(item.getIdUnico().equals(identificador)){
                return item;

            }
        }
        throw new ItemNotExist("el item buscado no se encontro");
    }

    @Override
    public void filtrar(String genero) {
        for (T item: Itemmap.values()){
            if(item instanceof Juego && Objects.equals(item.getGenero(), genero)){
                System.out.println(item.toString());
            } else if (item instanceof Expansion && Objects.equals(item.getGenero(), genero)) {
                System.out.println(item.toString());
            }
        }

    }


}
