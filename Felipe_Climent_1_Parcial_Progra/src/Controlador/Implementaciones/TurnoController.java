package Controlador.Implementaciones;

import Controlador.Excepciones.TurnoNoValidoEx;
import Controlador.Excepciones.MascotaNoExistEx;
import Controlador.Excepciones.VeterinarioNoExistEx;
import Modelo.Implementaciones.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class TurnoController {
    private final VeterinarioDao veterinarioDao;
    private final MascotaDao mascotaDao;
    private final TurnoDao turnoDao;


    public TurnoController() {
        this.veterinarioDao = new VeterinarioDao();
        this.mascotaDao = new MascotaDao();
        this.turnoDao = new TurnoDao();
    }



    public void registrarTurno(Turno turno)throws VeterinarioNoExistEx, MascotaNoExistEx, TurnoNoValidoEx {
        if(turno.getFecha_hora().isBefore(LocalDateTime.now())){
            throw new TurnoNoValidoEx("el horario es invalido");
        }
        if(veterinarioDao.existeVeterinario(turno.getId_veterinario()).isEmpty()){
            throw new VeterinarioNoExistEx("el veterinario no existe");
        }
        if(mascotaDao.buscarMXid(turno.getId_mascota()).isEmpty()){
            throw new MascotaNoExistEx("la mascota no existe");
        }

        turnoDao.insertarT(turno);


    }

    public void finalizarTurno(int idturno){
        turnoDao.modificarEstado(idturno,Estado.REALIZADO);
    }

    public void listarTxM(int m_id){
        turnoDao.listarTXM(m_id).forEach(System.out::println);
    }

    public void listarXestado(Estado estado){
        turnoDao.listarTXestado(estado).forEach(System.out::println);
    }

}
