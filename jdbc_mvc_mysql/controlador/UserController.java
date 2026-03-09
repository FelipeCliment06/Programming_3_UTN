package controlador;

import modelo.User;
import modelo.UserDAO;

import java.util.List;

// Controlador que conecta la vista con el modelo
public class UserController {
    private UserDAO dao;

    public UserController() {
        dao = new UserDAO();
    }

    public void agregarUsuario(String nombre) {
        dao.insertar(new User(0, nombre));
    }

    public List<User> listarUsuarios() {
        return dao.obtenerTodos();
    }

    public void actualizarUsuario(int id, String nuevoNombre) {
        dao.actualizar(new User(id, nuevoNombre));
    }

    public void eliminarUsuario(int id) {
        dao.eliminar(id);
    }
}