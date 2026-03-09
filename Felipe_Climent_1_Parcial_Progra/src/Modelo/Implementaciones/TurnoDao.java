package Modelo.Implementaciones;

import Modelo.Conexion.DBConnection;

import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class TurnoDao {

    private final Connection conn;

    public TurnoDao() {
        this.conn = DBConnection.getInstance().getConnection();
    }

    public void insertarT(Turno t){
        String sql="INSERT INTO turno (id_mascota,id_veterinario,fecha_hora,estado) VALUES (?,?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1, t.getId_mascota());
            pstmt.setInt(2,t.getId_veterinario());
            pstmt.setTimestamp(3,Timestamp.valueOf(t.getFecha_hora()));
            pstmt.setString(4,t.getEstado().name());

            pstmt.executeUpdate();
            System.out.println("se inserto correctamete el turno");
        } catch (SQLException e) {
            System.out.println("ERROR AL INGRESAR UN TURNO");;
        }
    }


    public void modificarEstado(int id, Estado newEstado){
        String sql="UPDATE turno SET estado = ? WHERE id = ? ";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,newEstado.toString());
            pstmt.setInt(2,id);
            pstmt.executeUpdate();


        } catch (SQLException e) {
            System.out.println("ERROR AL MODIFICAR ESTADO"+e.getMessage());
        }
    }


    public ArrayList<Turno> listarTXM(int m_id){
        ArrayList<Turno>list=new ArrayList<>();
        String sql="SELECT * FROM turno WHERE id_mascota = ?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,m_id);
            ResultSet rs= pstmt.executeQuery();

            while (rs.next()){
                Turno t=new Turno();
                t.setId(rs.getInt("id"));
                t.setId_mascota(m_id);
                t.setId_veterinario(rs.getInt("id_veterinario"));
                t.setFecha_hora(rs.getTimestamp("fecha_hora").toLocalDateTime());
                t.setEstado(Estado.valueOf(rs.getString("estado")));
                list.add(t);
            }

        } catch (SQLException e) {
            System.out.println("ERROR AL LISTAR POR MASCOTA"+ e.getMessage());
        }

        return list;
    }


    public ArrayList<Turno> listarTXestado(Estado estado){
        String sql="SELECT * FROM turno WHERE estado = ?";
        ArrayList<Turno>list=new ArrayList<>();
        try(PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1, estado.name());
            ResultSet rs= pstmt.executeQuery();
            while (rs.next()){
                Turno t=new Turno();
                t.setId(rs.getInt("id"));
                t.setId_mascota(rs.getInt("id_mascota"));
                t.setId_veterinario(rs.getInt("id_veterinario"));
                t.setFecha_hora(rs.getTimestamp("fecha_hora").toLocalDateTime());
                t.setEstado(Estado.valueOf(rs.getString("estado")));
                list.add(t);
            }

        } catch (SQLException e) {
            System.out.println("ERROR AL LISTAR POR ESTADO"+ e.getMessage());
        }

        return list;
    }

}
