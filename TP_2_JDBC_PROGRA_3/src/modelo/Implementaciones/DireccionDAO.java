package modelo.Implementaciones;

import com.sun.source.tree.TryTree;

import java.sql.*;
import java.util.ArrayList;

public class DireccionDAO {

    private final Connection conn;

    public DireccionDAO() {
        this.conn= MySqlConexion.getInstance().getConnection();
        crearTablaSiNoExiste();
    }

    private void crearTablaSiNoExiste(){
        String sql= """
                CREATE TABLE direcciones (
                id INTEGER PRIMARY KEY auto_increment,
                calle varchar(50) NOT NULL,
                altura INTEGER NOT NULL,
                alumno_id INTEGER NOT NULL,
                FOREIGN KEY (alumno_id) REFERENCES alumnos(id) ON DELETE CASCADE
                )
              """;
        try (Statement stmt= conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabla 'direcciones' verificada");

        } catch (SQLException e) {
            System.out.println(" Error creando tabla 'direcciones'"+e.getMessage());

        }
    }

    public void insertarDireccione(Direcciones direccion){
        String sql=" INSERT INTO direcciones(calle,altura,alumno_id) VALUES(?,?,?)";
        try (PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setString(1,direccion.getCalle());
            ps.setInt(2,direccion.getAltura());
            ps.setInt(3,direccion.getAlumnoId());
            ps.executeUpdate();
            System.out.println("Dirrecion insertada.");
        } catch (SQLException e) {
            System.out.println("Error al insertar la direccion: "+e.getMessage());

        }
    }

    public ArrayList<Direcciones> listarDirecciones(){
        ArrayList<Direcciones> lista=new ArrayList<>();
        String sql="SELECT * FROM direcciones";
        try (Statement stmt= conn.createStatement(); ResultSet rs=stmt.executeQuery(sql)){

            while (rs.next()){
                Direcciones d=new Direcciones();
                d.setId(rs.getInt("id"));
                d.setCalle(rs.getString("calle"));
                d.setAltura(rs.getInt("altura"));
                d.setAlumnoId(rs.getInt("alumno_id"));
                lista.add(d);

            }

        } catch (SQLException e) {
            System.out.println("Error listando direcciones"+e.getMessage());
        }
        return lista;
    }

    public ArrayList<Direcciones> listarXalumno(int alumno_id){
        ArrayList<Direcciones> list=new ArrayList<>();
        String sql= "SELECT * FROM direcciones WHERE alumno_id = ?";
        try (PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setInt(1,alumno_id);
            ResultSet rs= ps.executeQuery();
            while (rs.next()){
                Direcciones d=new Direcciones();
                d.setId(rs.getInt("id"));
                d.setCalle(rs.getString("calle"));
                d.setAltura(rs.getInt("altura"));
                d.setAlumnoId(rs.getInt("alumno_id"));
                list.add(d);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar X alumno: "+e.getMessage());
        }
        return list;
    }

    public void eliminarDireccion(int id){
        String sql="DELETE FROM direcciones WHERE id = ?";
        try (PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setInt(1,id);
            int filas=ps.executeUpdate();
            System.out.println(filas > 0 ? "direccion eliminada":"Direccion no encontrada");

        } catch (SQLException e) {
            System.out.println("Erro eliminando direccion: "+ e.getMessage());
        }
    }

}
