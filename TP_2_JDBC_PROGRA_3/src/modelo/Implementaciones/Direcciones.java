package modelo.Implementaciones;

public class Direcciones {
    private int id;
    private String calle;
    private int altura;
    private int alumnoId;


    public Direcciones(String calle, int altura, int alumnoId) {
        this.calle = calle;
        this.altura = altura;
        this.alumnoId = alumnoId;
    }

    public Direcciones() {
    }

    public int getId() {
        return id;
    }

    public String getCalle() {
        return calle;
    }

    public int getAltura() {
        return altura;
    }

    public int getAlumnoId() {
        return alumnoId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void setAlumnoId(int alumnoId) {
        this.alumnoId = alumnoId;
    }

    @Override
    public String toString() {
        return "Direcciones{" +
                "id=" + id +
                ", calle='" + calle + '\'' +
                ", altura=" + altura +
                ", alumnoId=" + alumnoId +
                '}';
    }
}
