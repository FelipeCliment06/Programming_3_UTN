package Model.Implementations;

import Model.Connection.MySqlConexion;
import Model.Enum.Estado;
import Model.Interfaces.ITurnoDao;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class TurnoDao implements ITurnoDao {

    Connection conn;

    public TurnoDao() {
        this.conn = MySqlConexion.getInstance().getConn();
    }


    @Override
    public void insertarTurno(Turno t) {
        String sql="INSERT INTO turnos (cliente_id, peluquero_id,fecha_hora,servicio,estado)" +
                "values(?,?,?,?,?)";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,t.getCliente_id());
            pstmt.setInt(2,t.getPeluquero_id());
            pstmt.setTimestamp(3,Timestamp.valueOf(t.getFecha_hora()));
            pstmt.setString(4,t.getServicio());
            pstmt.setString(5,t.getEstado().name());
            pstmt.executeUpdate();

            System.out.println("se ingreso correctamente");
        } catch (SQLException e) {
            System.out.println("error al ingresar el obj");
        }
    }

    @Override
    public ArrayList<Turno> listarTurnosXpeluquero(int peluquero_id) {
        String sql="SELECT * FROM turno WHERE id_peluquero = ? and fecha_hora > now() order by fecha_hora ";
        ArrayList<Turno> list=new ArrayList<>();
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,peluquero_id);
            ResultSet rs= pstmt.executeQuery();
            Turno t=new Turno();
            while (rs.next()){
                list.add(mapearturno(rs));
            }
            System.out.println("listado correctamente");

        } catch (SQLException e) {
            System.out.println("error al listar los turnos por peluquero");
        }
        return null;
    }

    @Override
    public void modificarEstado(int id, Estado nuevoestado) {
        String sql="UPDATE turno SET estado = ? WHERE id=?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setString(1,nuevoestado.name());
            pstmt.setInt(2,id);

            System.out.println("se mofifico el estado");

        } catch (SQLException e) {
            System.out.println("error modificando ");
        }

    }

    @Override
    public ArrayList<Turno> listarXcliente(int cliente_id) {
        ArrayList<Turno>list = new ArrayList<>();
        String sql="SELECT * FROM turnos WHERE cliente_id=?";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,cliente_id);
            ResultSet rs= pstmt.executeQuery();

            while (rs.next()){
                list.add(mapearturno(rs));
            }

            System.out.println("listado correctamente");


        } catch (SQLException e) {
            System.out.println("error al listar los turnos por cliente"+ e.getMessage());
        }
        return list;
    }

    @Override
    public boolean sesuperponenlosturnos(int peluquero_id, LocalDateTime fecha) {
        String sql= "SELECT count(*) FROM turnos WHERE peluquero_id=? and fecha_hora=? ";
        try (PreparedStatement pstmt= conn.prepareStatement(sql)){
            pstmt.setInt(1,peluquero_id);
            pstmt.setTimestamp(2,Timestamp.valueOf(fecha));
            ResultSet rs=pstmt.executeQuery();

            if(rs.next()){
                return rs.getInt(1)>0;
            }



        } catch (SQLException e) {
            System.out.println("Error al verificar superposicion de turnos");
        }

        return false;
    }


    public Turno mapearturno(ResultSet rs) {
           Turno t=new Turno();
       try {
           t.setCliente_id(rs.getInt("cliente_id"));
           t.setPeluquero_id(rs.getInt("peluquero_id"));
           t.setFecha_hora(rs.getTimestamp("fecha_hora").toLocalDateTime());
           t.setServicio(rs.getString("servicio"));
           t.setEstado(Estado.valueOf(rs.getString("estado")));
           t.setId(rs.getInt("id"));
       } catch (SQLException e) {
           System.out.println("error al mapear el turno"+ e.getMessage());
       }

        return t;
    }
}
