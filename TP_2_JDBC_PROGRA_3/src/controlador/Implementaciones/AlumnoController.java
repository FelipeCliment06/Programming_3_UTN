package controlador.Implementaciones;

import modelo.Exceptions.AlumnoNoEncontradoEx;
import modelo.Implementaciones.Alumno;
import modelo.Implementaciones.AlumnoDAO;

public class AlumnoController {
    private final AlumnoDAO alumnoDAO;

    public AlumnoController() {
        this.alumnoDAO = new AlumnoDAO();

    }

    public void crearAlumno(String nobre, String apellido,int edad, String email){
        Alumno alumno=new Alumno(nobre,apellido,edad,email);
        alumnoDAO.insertarAlumno(alumno);
    }

    public void mostrarAlumnos(){
        alumnoDAO.listarAlumno().forEach(System.out::println);
    }

    public void actualizarEdad(int id, int nuevaEdad){
        alumnoDAO.actualizarEdad(id,nuevaEdad);
    }

    public void eliminarAlumno(int id){
        try {
            alumnoDAO.eliminarAlumno(id);

        } catch (AlumnoNoEncontradoEx e) {
            System.out.println(e.getMessage());;
        }
    }

}
