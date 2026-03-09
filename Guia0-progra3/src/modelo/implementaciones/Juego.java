package modelo.implementaciones;

public class Juego extends ItemBiblioteca{

    private int num_version;

    public Juego(String titulo, String creador, String genero, int num_version) {
        super(titulo, creador, genero);
        this.num_version = num_version;
    }

    public Juego() {
    }

    public int getNum_version() {
        return num_version;
    }

    public void setNum_version(int num_version) {
        this.num_version = num_version;
    }

    @Override
    public String toString() {
        return "Juego{" +
                "num_version=" + num_version +
                "} " + super.toString();
    }
}
