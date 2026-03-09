package Model.Interfaces;

import Model.Implementations.Cliente;
import Model.Implementations.Peluquero;
import Model.Implementations.PeluqueroDao;

import java.util.ArrayList;
import java.util.Optional;

public interface IPeluqueroDao extends IDAO{
    void insertarPeluquero(Peluquero peluquero);
    void modificar (int id, String nombre, String especialidad);
    Optional<Peluquero> buscar_PeluqueroXid(int id);
    ArrayList<Peluquero> listarTodos();
}
