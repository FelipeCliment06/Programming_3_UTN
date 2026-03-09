package Model.Interfaces;

import Model.Enum.Estado;
import Model.Implementations.Cliente;
import Model.Implementations.Peluquero;
import Model.Implementations.Turno;

import java.time.LocalDateTime;
import java.util.ArrayList;

public interface ITurnoDao {

    void insertarTurno(Turno t);
    ArrayList<Turno> listarTurnosXpeluquero(int peluquero_id);
    void modificarEstado(int id, Estado estado);
    ArrayList<Turno> listarXcliente(int cliente_id);
    boolean sesuperponenlosturnos(int peluquero_id, LocalDateTime fecha);


}
