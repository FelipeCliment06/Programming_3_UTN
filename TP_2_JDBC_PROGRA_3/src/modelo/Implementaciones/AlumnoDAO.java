package modelo.Implementaciones;

import modelo.Exceptions.AlumnoNoEncontradoEx;

import java.sql.*;
import java.util.ArrayList;

public class AlumnoDAO {

    private final Connection conn;


    public AlumnoDAO() {
        this.conn = MySqlConexion.getInstance().getConnection();
        crearTablaSiNoExiste();

    }

    private void crearTablaSiNoExiste(){
        String sql= """
                CREATE TABLE alumnos (
                id INTEGER PRIMARY KEY auto_increment,
                nombre varchar(50) NOT NULL,
                apellido varchar(50) NOT NULL,
                edad INTEGER NOT NULL,
                email varchar(100) UNIQUE NOT NULL
                )
                """;
        try (Statement stmt=conn.createStatement()){
            stmt.execute(sql);
            System.out.println("✅ Tabla 'alumnos' verificada.");

        } catch (SQLException e) {
            System.out.println("❌ Error creando la tabla alumnos: "+e.getMessage());
        }
    }

    public void insertarAlumno(Alumno alumno){
        String sql="INSERT INTO alumnos (nombre, apellido, edad, email) VALUES (?, ?, ?, ?)";
        try(PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellido());
            ps.setInt(3,alumno.getEdad());
            ps.setString(4, alumno.getEmail());
            ps.executeUpdate();
            System.out.println("✅ Alumno insertado.");
        } catch (SQLException e) {
            System.out.println("❌ Error insertando el alumno: "+ e.getMessage());
        }
    }

    public ArrayList<Alumno> listarAlumno(){
        ArrayList<Alumno> list=new ArrayList<>();
        String sql="SELECT * FROM alumnos";
        try (Statement stmt= conn.createStatement(); ResultSet rs=stmt.executeQuery(sql)){
            while (rs.next()){
                Alumno a =new Alumno();
                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setApellido(rs.getString("apellido"));
                a.setEdad(rs.getInt("edad"));
                a.setEmail(rs.getString("email"));
                list.add(a);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error listando alumnos: "+ e.getMessage());
        }

        return list;
    }

    public void  actualizarEdad(int id, int edad){
        String sql= "UPDATE alumnos SET edad = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,edad);
            ps.setInt(2,id);
            int filas=ps.executeUpdate();
            System.out.println(filas>0 ? "Edad Actualizada " : "Alumno no encontrado");
        } catch (SQLException e) {
            System.out.println(" Error acualizando la edad: "+e.getMessage());

        }
    }

    public void eliminarAlumno(int id) throws AlumnoNoEncontradoEx {
        String sql="DELETE FROM alumnos WHERE id = ?";
        try (PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setInt(1,id);
            int filas=ps.executeUpdate();

            if(filas > 0){
                System.out.println("alumno eliminado");
            }
            else {
                throw new AlumnoNoEncontradoEx("alumno no encontrado");
            }

        } catch (SQLException e) {
            System.out.println("Error eliminando el alumno. "+e.getMessage());
        }
    }




}
