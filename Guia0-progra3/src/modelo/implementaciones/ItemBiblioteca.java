package modelo.implementaciones;

import modelo.interfaces.Media;

import java.util.Objects;
import java.util.UUID;

public class ItemBiblioteca implements  Media {

    private String titulo;
    private String creador;
    private String genero;
    private UUID idUnico;


    public ItemBiblioteca(String titulo, String creador, String genero) {
        this.titulo = titulo;
        this.creador = creador;
        this.genero = genero;
        this.idUnico = UUID.randomUUID() ;
    }

    public ItemBiblioteca() {

    }


    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public void setCreador(String creador) {
        this.creador = creador;
    }


    public void setGenero(String genero) {
        this.genero = genero;
    }



    @Override
    public String toString() {
        return "videoJuego{" +
                "titulo='" + titulo + '\'' +
                ", creador='" + creador + '\'' +
                ", genero='" + genero + '\'' +
                ", idUnico=" + idUnico +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemBiblioteca that = (ItemBiblioteca) o;
        return Objects.equals(idUnico, that.idUnico);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idUnico);
    }


    @Override
    public String getTitulo() {
        return this.titulo;
    }

    @Override
    public String getCreador() {
        return this.creador;
    }

    @Override
    public String getGenero() {
        return this.genero;
    }

    @Override
    public UUID getIdUnico() {
        return this.idUnico;
    }

    @Override
    public int compareTo(Media o) {
        return this.titulo.compareTo(o.getTitulo());
    }
}
