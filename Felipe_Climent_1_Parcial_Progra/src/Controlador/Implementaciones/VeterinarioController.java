package Controlador.Implementaciones;

import Modelo.Implementaciones.Veterinario;
import Modelo.Implementaciones.VeterinarioDao;

import java.util.Objects;

public class VeterinarioController {
    private final VeterinarioDao veterinarioDao;

    public VeterinarioController() {
        this.veterinarioDao = new VeterinarioDao();
    }



    public void ingresarV(Veterinario v){
        veterinarioDao.insertar(v);
    }



    public void vetenarioXespe(String especialidad){
        veterinarioDao.listarTodos().stream()
                .filter(v -> v.getEspecialidad().equals(especialidad))
                .forEach(System.out::println);

    }


}
