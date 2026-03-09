package repositorio.interfaces;

import modelo.implementaciones.ItemBiblioteca;
import modelo.interfaces.Media;

import java.util.UUID;

public interface repositorio <T> {
    void agregar( T item);
    void eliminar(UUID uuid);/// ver porq es por id
    void mostrar();
    T buscarXid(UUID identificador);
    void filtrar(String genero);


}
