package Modelo.Implementaciones;

import Modelo.Conexion.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class MascotaDao {

    private final Connection conn;

    public MascotaDao() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    public void insertarM(Mascota m){
        String sql="INSERT INTO mascota (nombre, especie, raza,edad,id_duenio)VALUES (?,?,?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1, m.getNombre());
            pstmt.setString(2, m.getEspecie());
            pstmt.setString(3, m.getRaza());
            pstmt.setInt(4,m.getEdad());
            pstmt.setInt(5,m.getId_duenio());

            pstmt.executeUpdate();
            System.out.println("mascota ingresada");

        } catch (SQLException e) {
            System.out.println("ERROR AL INSERTAR MASCOTA"+e.getMessage());
        }
    }

    public Optional<Mascota> buscarMXid(int id){
        String sql="SELECT * FROM mascota WHERE id=?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            ResultSet rs= pstmt.executeQuery();

            if(rs.next()){
                Mascota mascota=new Mascota();
                mascota.setId(rs.getInt("id"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEspecie(rs.getString("especie"));
                mascota.setRaza(rs.getString("raza"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setId_duenio(rs.getInt("id_duenio"));

                return Optional.of(mascota);
            }
        } catch (SQLException e) {
            System.out.println("ERROR AL BUSCAR LA MASCOTA"+ e.getMessage());
        }
        return Optional.empty();
    }


}
