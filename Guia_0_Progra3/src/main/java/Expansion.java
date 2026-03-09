import javax.swing.*;
import java.util.Date;

public class Expansion extends ItemBiblioteca {

    public String fecha_lanzamiento;

    public Expansion(String titulo, String creador, String genero, String fecha_lanzamiento) {
        super(titulo, creador, genero);
        this.fecha_lanzamiento = fecha_lanzamiento;
    }

    public Expansion() {
    }

    public String getFecha_lanzamiento() {
        return fecha_lanzamiento;
    }

    public void setFecha_lanzamiento(String fecha_lanzamiento) {
        this.fecha_lanzamiento = fecha_lanzamiento;
    }

    @Override
    public String toString() {
        return "Expansion{" +
                "fecha_lanzamiento='" + fecha_lanzamiento + '\'' +
                "} " + super.toString();
    }
}
