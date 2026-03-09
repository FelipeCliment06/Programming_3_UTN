package Modelo.Implementaciones;



import java.time.LocalDateTime;

public class Turno {

    private int id;
    private int id_mascota;
    private int id_veterinario;
    private LocalDateTime fecha_hora;
    private Estado estado;

    public Turno(int id, int id_mascota, int id_veterinario, LocalDateTime fecha_hora) {
        this.id = id;
        this.id_mascota = id_mascota;
        this.id_veterinario = id_veterinario;
        this.fecha_hora = fecha_hora;
        this.estado = Estado.PENDIENTE;
    }

    public Turno(int id_mascota, int id_veterinario,LocalDateTime fecha_hora) {
        this.id_mascota = id_mascota;
        this.id_veterinario = id_veterinario;
        this.fecha_hora = fecha_hora;
        this.estado = Estado.PENDIENTE;
    }

    public Turno() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_mascota() {
        return id_mascota;
    }

    public void setId_mascota(int id_mascota) {
        this.id_mascota = id_mascota;
    }

    public int getId_veterinario() {
        return id_veterinario;
    }

    public void setId_veterinario(int id_veterinario) {
        this.id_veterinario = id_veterinario;
    }

    public LocalDateTime getFecha_hora() {
        return fecha_hora;
    }

    public void setFecha_hora(LocalDateTime fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Turno{" +
                "id=" + id +
                ", id_mascota=" + id_mascota +
                ", id_veterinario=" + id_veterinario +
                ", fecha_hora=" + fecha_hora +
                ", estado=" + estado +
                '}';
    }
}
