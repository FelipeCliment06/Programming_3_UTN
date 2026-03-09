package Controlador.Implementaciones;

import Modelo.Implementaciones.Mascota;
import Modelo.Implementaciones.MascotaDao;

public class MascotaController {
    private final MascotaDao mascotaDao;

    public MascotaController() {
        this.mascotaDao = new MascotaDao();
    }



    public void insertarM(Mascota m){

        mascotaDao.insertarM(m);


    }


}
