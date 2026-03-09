package repositorio.implementaciones;

import modelo.implementaciones.*;
import repositorio.interfaces.IgestorPagos;

import java.util.LinkedList;

public class GestorPagos implements IgestorPagos {

    public LinkedList<Pago> listPagos;

    public GestorPagos() {
        this.listPagos = new LinkedList<>();
    }

    @Override
    public void registrarPago(Pago pago) {
        listPagos.add(pago);
    }

    @Override
    public void procesarPagos() {

        for (Pago pago:listPagos){
            try {
                pago.procesarPago();
            } catch (Exception e) {
                System.out.println("Error procesando el pago: " + e.getMessage());
            }

        }

    }
}
