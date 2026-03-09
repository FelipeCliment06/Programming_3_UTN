package controlador.Implementaciones;

import modelo.Implementaciones.DireccionDAO;
import modelo.Implementaciones.Direcciones;

public class DireccionesController {
    private final DireccionDAO direccionDAO;

    public DireccionesController() {
        this.direccionDAO = new DireccionDAO();
    }

    public void crearDireccion(String calle, int altura, int alumnoID){
        Direcciones d=new Direcciones(calle,altura,alumnoID);
        direccionDAO.insertarDireccione(d);
    }

    public void mostrarDirecciones(){
        direccionDAO.listarDirecciones().forEach(System.out::println);
    }

    public void mostraDirecXAlumno(int alumnoId){
        direccionDAO.listarXalumno(alumnoId).forEach(System.out::println);
    }

    public void eliminarDireccion(int id){
        direccionDAO.eliminarDireccion(id);
    }

}
