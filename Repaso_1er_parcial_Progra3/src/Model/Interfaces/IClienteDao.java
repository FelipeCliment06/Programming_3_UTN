package Model.Interfaces;

import Model.Implementations.Cliente;

import java.util.ArrayList;
import java.util.Optional;

public interface IClienteDao extends IDAO {
    void insertarCliente(Cliente cliente);
    void modificar (int id, String nombre, String telefono,String email);
    Optional<Cliente> buscar_clieneXid(int id);
    ArrayList<Cliente> listarTodos();
}

