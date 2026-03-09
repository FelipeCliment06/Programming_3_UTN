package Model.Implementations;

import Model.Connection.MySqlConexion;
import Model.Exceptions.PeluqueroNoEncontradoEx;
import Model.Interfaces.IPeluqueroDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class PeluqueroDao implements IPeluqueroDao {

    private static Connection conn;

    public PeluqueroDao() {
        this.conn = MySqlConexion.getInstance().getConn();
        createTable();
    }

    public void createTable(){
        String sql= """
                CREATE TABLE peluquero (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nombre VARCHAR(100) NOT NULL,
                especialidad VARCHAR(50)
                )
                """;
        try (Statement stmt= conn.createStatement()){
            stmt.execute(sql);
            System.out.println("Tabla Peluquero creada correctamente");
        } catch (SQLException e) {
            System.out.println("Error creando la tabla peluquero");;
        }
    }

    @Override
    public void insertarPeluquero(Peluquero peluquero) {
        String sql="INSERT INTO peluquero (nombre, especialidad)" +
                "value(?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,peluquero.getNombre());
            pstmt.setString(1, peluquero.getEspecialidad());
            pstmt.executeUpdate();

            System.out.println("Peluquero insertado");
        } catch (SQLException e) {
            System.out.println("Error al insertar peluquero"+e.getMessage());
        }

    }

    @Override
    public void eliminarXid(int id) throws PeluqueroNoEncontradoEx {
        String sql="DELETE FROM peuquero where id=?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);

            int filas= pstmt.executeUpdate();
            if(filas>0){
                System.out.println("Peluquero eliminado");
            }
            else {
                throw new PeluqueroNoEncontradoEx("peluquero no encontrado");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void modificar(int id, String nombre, String especialidad) throws PeluqueroNoEncontradoEx {
        String sql="UPDATE peluquero SET nombre = ?, especialidad = ?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,nombre);
            pstmt.setString(2,especialidad);
            int filas=pstmt.executeUpdate();
            if(filas>0){
                System.out.println("peluquero modificado");
            }
            else {
                throw new PeluqueroNoEncontradoEx("peluquero no encontrado");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Optional<Peluquero> buscar_PeluqueroXid(int id) throws PeluqueroNoEncontradoEx{
        String sql="SELECT * FROM peluquero WHERE id = ?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            ResultSet rs= pstmt.executeQuery();
            if(rs.next()){
                Peluquero p=new Peluquero();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setEspecialidad(rs.getString("especialidad"));
                System.out.println("peluquero encontrado");
                return Optional.of(p);
            }
            else {
                throw new PeluqueroNoEncontradoEx("peluquero no encontrado");
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar peluquero");
        }

        return Optional.empty();
    }

    @Override
    public ArrayList<Peluquero> listarTodos() throws PeluqueroNoEncontradoEx{
        String sql="SELECT * FROM peluquero";
        ArrayList<Peluquero>list=new ArrayList<>();
        try (Statement stmt= conn.createStatement();ResultSet rs=stmt.executeQuery(sql)){

            while (rs.next()) {
                Peluquero p = new Peluquero();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setEspecialidad(rs.getString("especialidad"));

                list.add(p);

            }

            if (list.isEmpty()) {
                throw new PeluqueroNoEncontradoEx("No se encontraron peluqueros.");
            } else {
                System.out.println("Se listó correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al listar peluqueros"+ e.getMessage());
        }
        return list;
    }

}
