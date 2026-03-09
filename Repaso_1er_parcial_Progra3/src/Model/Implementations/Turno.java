package Model.Implementations;

import Model.Enum.Estado;

import java.time.LocalDateTime;
import java.util.Objects;

public class Turno {
    private int id;
    private int cliente_id;
    private int peluquero_id;
    private LocalDateTime fecha_hora;
    private String servicio;
    private Estado estado;

    public Turno(int cliente_id, int peluquero_id, LocalDateTime fecha_hora, String servicio, Estado estado) {
        this.cliente_id = cliente_id;
        this.peluquero_id = peluquero_id;
        this.fecha_hora = fecha_hora;
        this.servicio = servicio;
        this.estado = estado;
    }

    public Turno() {
    }

    public int getId() {
        return id;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public int getPeluquero_id() {
        return peluquero_id;
    }

    public LocalDateTime getFecha_hora() {
        return fecha_hora;
    }

    public String getServicio() {
        return servicio;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }

    public void setPeluquero_id(int peluquero_id) {
        this.peluquero_id = peluquero_id;
    }

    public void setFecha_hora(LocalDateTime fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Turno turno = (Turno) o;
        return id == turno.id && cliente_id == turno.cliente_id && peluquero_id == turno.peluquero_id && Objects.equals(fecha_hora, turno.fecha_hora) && Objects.equals(servicio, turno.servicio) && estado == turno.estado;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cliente_id, peluquero_id, fecha_hora, servicio, estado);
    }

    @Override
    public String toString() {
        return "Turno{" +
                "id=" + id +
                ", cliente_id=" + cliente_id +
                ", peluquero_id=" + peluquero_id +
                ", fecha_hora=" + fecha_hora +
                ", servicio='" + servicio + '\'' +
                ", estado=" + estado +
                '}';
    }
}
