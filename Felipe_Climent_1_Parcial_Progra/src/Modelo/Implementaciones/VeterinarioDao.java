package Modelo.Implementaciones;

import Modelo.Conexion.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VeterinarioDao {

    private final Connection conn;

    public VeterinarioDao() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    public void insertar(Veterinario v){
        String sql="INSERT INTO veterinario (nombre,matricula, especialidad) VALUES(?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1, v.getNombre());
            pstmt.setString(2,v.getMatricula());
            pstmt.setString(3,v.getEspecialidad());
            pstmt.executeUpdate();
            System.out.println("veterinario insertado");

        } catch (SQLException e) {
            System.out.println("ERROR AL INSERTAR EL VETERINADIO"+e.getMessage());;
        }
    }

    public ArrayList<Veterinario> listarTodos(){
        String sql="SELECT * FROM veterinario";
        ArrayList<Veterinario>list=new ArrayList<>();
        try (Statement stmt= conn.createStatement(); ResultSet rs= stmt.executeQuery(sql)){
            while (rs.next()){
                list.add(mapearV(rs));

            }
            System.out.println("se listo correctamnete");
        } catch (SQLException e) {
            System.out.println("ERROR AL LISTAR VETERINARIOS"+e.getMessage());
        }
        return list;

    }

    public void modificarV(int id, String nombre, String matricula, String especialidad){
        String sql="UPDATE veterinario SET nombre = ?, matricula = ?, especialidad = ? WHERE id = ?";

        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,nombre);
            pstmt.setString(2,matricula);
            pstmt.setString(3,especialidad);
            pstmt.setInt(4,id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERROR AL MODIFICAR EL VETERINARIO");
        }
    }

    public void eliminar(int id){
        String sql="DELETE FROM veterinario WHERE id = ?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Veterinario> existeVeterinario(int id){
        String sql="SELECT * FROM veterinario WHERE id = ?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            ResultSet rs= pstmt.executeQuery();

            if(rs.next()) {
                Veterinario v=mapearV(rs);
                return Optional.of(v);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }


    public Veterinario mapearV(ResultSet rs){
        Veterinario v=new Veterinario();
        try {

           v.setId(rs.getInt("id"));
           v.setNombre(rs.getString("nombre"));
           v.setMatricula(rs.getString("matricula"));
           v.setEspecialidad(rs.getString("especialidad"));
       } catch (SQLException e) {
           System.out.println("ERROR MAPEANDO EL VETERINARIO");;
       }
        return v;
    }



}
