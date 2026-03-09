package modelo.interfaces;

import modelo.implementaciones.ItemBiblioteca;
import repositorio.implementaciones.Biblioteca;

import java.util.Comparator;
import java.util.UUID;

public interface Media extends Comparable<Media> {
    String getTitulo();
    public String getCreador();
    public String getGenero();
    public UUID getIdUnico();

}
