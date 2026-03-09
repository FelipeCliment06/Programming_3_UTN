package Controlador.Implementaciones;

import Modelo.Implementaciones.Duenio;
import Modelo.Implementaciones.DuenioDao;

public class DuenioController {

    private final DuenioDao duenioDao;

    public DuenioController() {
        this.duenioDao = new DuenioDao();
    }

    public void insertarDuenio(Duenio d){
        duenioDao.insertarD(d);
    }
}
