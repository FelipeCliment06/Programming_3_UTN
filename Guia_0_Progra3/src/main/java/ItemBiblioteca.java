import java.util.Objects;
import java.util.UUID;

public abstract class ItemBiblioteca implements Comparable<ItemBiblioteca>{
//Título, Creador, Género, Identificador único.

private String titulo;
private String creador;
private String genero;
private UUID idUnico;

    public ItemBiblioteca(String titulo, String creador, String genero) {
        this.titulo = titulo;
        this.creador = creador;
        this.genero = genero;
        this.idUnico = UUID.randomUUID();
    }

    public ItemBiblioteca() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCreador() {
        return creador;
    }

    public void setCreador(String creador) {
        this.creador = creador;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public UUID getIdUnico() {
        return idUnico;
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
    public int compareTo(ItemBiblioteca item2) {
        return this.idUnico.compareTo(item2.getIdUnico());
    }
}
