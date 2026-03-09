package Modelo.Implementaciones;

import Modelo.Conexion.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DuenioDao {

    private final Connection conn;

    public DuenioDao() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    public void insertarD(Duenio d){
        String sql="INSERT INTO duenio (nombre_completo,dni,telefono) VALUES(?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,d.getNombre_completo());
            pstmt.setString(2, d.getDni());
            pstmt.setString(3,d.getTelefono());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERROR AL INGRESAR DUENIO"+e.getMessage());
        }
    }
}













