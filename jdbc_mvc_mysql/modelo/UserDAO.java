package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Clase encargada de interactuar con la base de datos
public class UserDAO {
    private Connection conn;

    public UserDAO() {
        conn = Conexion.conectar();
        crearTablaSiNoExiste();
    }

    // Se asegura de que la tabla exista antes de operar
    private void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (id INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(100))";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creando tabla: " + e.getMessage());
        }
    }

    // Inserta un nuevo usuario
    public void insertar(User user) {
        String sql = "INSERT INTO usuarios(nombre) VALUES(?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getNombre());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error insertando usuario: " + e.getMessage());
        }
    }

    // Devuelve la lista de usuarios existentes
    public List<User> obtenerTodos() {
        List<User> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                User u = new User(rs.getInt("id"), rs.getString("nombre"));
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error leyendo usuarios: " + e.getMessage());
        }

        return lista;
    }

    // Actualiza un usuario existente
    public void actualizar(User user) {
        String sql = "UPDATE usuarios SET nombre = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getNombre());
            pstmt.setInt(2, user.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error actualizando usuario: " + e.getMessage());
        }
    }

    // Elimina un usuario por su ID
    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error eliminando usuario: " + e.getMessage());
        }
    }

}