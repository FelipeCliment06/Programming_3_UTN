package Model.Implementations;


import Model.Connection.MySqlConexion;
import Model.Exceptions.ClienteNoEncontradoEx;
import Model.Interfaces.IClienteDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Optional;

public class ClienteDao implements IClienteDao {

    private final Connection conn;

    public ClienteDao() {
        this.conn =MySqlConexion.getInstance().getConn();
        createTable();
    }

    public void createTable(){
        String sql= """ 
                    CREATE TABLE cliente(
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    telefono VARCHAR(20),
                    email VARCHAR(100));
                    """;
        try (Statement sttmt = conn.createStatement()){
            sttmt.execute(sql);
            System.out.println("Se creo la tabla correctamente");
        } catch (SQLException e) {
            System.out.println("Error creando la tabla "+ e.getMessage());
        }

    }

    public void insertarCliente(Cliente cliente){

        String sql="INSERT INTO cliente (nombre,telefono,email)" +
                "VALUES(?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){

            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getTelefono());
            pstmt.setString(3, cliente.getEmail());
            pstmt.executeUpdate();

            System.out.println("el cliente fue ingresado correctamente");
        } catch (SQLException e) {
            System.out.println("error al ingresar el cliente"+ e.getMessage());
        }
    }

    public void eliminarXid(int Id)throws ClienteNoEncontradoEx{
        String sql="DELETE FROM cliente WHERE id=?";

        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,Id);

            int filas=pstmt.executeUpdate();
            if (filas > 0 ){
                System.out.println("cliente eliminado");
            }
            else {
                throw new ClienteNoEncontradoEx("cliente no encontrado");
            }
        } catch (SQLException e) {
            System.out.println("error al eliminar el cliente!!"+e.getMessage());
        }
    }

    public void modificar (int id, String nombre, String telefono,String email)throws ClienteNoEncontradoEx{
        String sql= "UPDATE cliente SET nombre = ?, telefono=?, email=? where id=?";

        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,nombre);
            pstmt.setString(2,telefono);
            pstmt.setString(3,email);
            pstmt.setInt(4,id);

            int filas=pstmt.executeUpdate();
            if(filas > 0) {
                System.out.println("Cliente modificado");
            }
            else {
                throw new ClienteNoEncontradoEx("Cliente no encontrado");
            }
        } catch (SQLException e) {
            System.out.println("Error al modificar el cliente"+ e.getMessage());
        }


    }

    public Optional<Cliente> buscar_clieneXid(int id)throws ClienteNoEncontradoEx {
        String sql="SELECT * FROM cliente WHERE id= ?";

        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            ResultSet rs= pstmt.executeQuery();
            if(rs.next()){
                Cliente c=new Cliente();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setTelefono(rs.getString("telefono"));
                c.setEmail(rs.getString("email"));

                System.out.println("Cliente encontrado");
                return Optional.of(c);
            }
            else {
                throw new ClienteNoEncontradoEx("Cliente no encontrado!!");
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar al cliente"+ e.getMessage());
        }
        return Optional.empty();
    }

    public ArrayList<Cliente> listarTodos()throws ClienteNoEncontradoEx{
        String sql="SELECT * FROM cliente";
        ArrayList<Cliente>list=new ArrayList<>();
        try (Statement stmt=conn.createStatement();ResultSet rs=stmt.executeQuery(sql)){

                while (rs.next()) {
                    Cliente c = new Cliente();
                    c.setId(rs.getInt("id"));
                    c.setNombre(rs.getNString("nombre"));
                    c.setTelefono(rs.getNString("telefono"));
                    c.setEmail(rs.getString("email"));
                    list.add(c);
                }
            if (list.isEmpty()) {
                throw new ClienteNoEncontradoEx("No se encontraron clientes.");
            } else {
                System.out.println("Se listó correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error listando clientes"+e.getMessage());
        }

        return list;
    }

}
