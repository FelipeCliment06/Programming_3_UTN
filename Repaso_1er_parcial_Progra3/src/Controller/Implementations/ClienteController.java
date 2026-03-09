package Controller.Implementations;

import Model.Implementations.Cliente;
import Model.Implementations.ClienteDao;

public class ClienteController {
    private final ClienteDao dao;

    public ClienteController() {
        this.dao = new ClienteDao();
    }

    public void insertar(Cliente cliente){
        dao.insertarCliente(cliente);
    }

    public void eliminarC(int idcliente){
        dao.eliminarXid();
    }

}
