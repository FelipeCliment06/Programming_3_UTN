package modelo.interfaces;

import excepciones.PagoException;

public interface Ipago {
    void procesarPago() throws PagoException;
    double getMonto();
}
