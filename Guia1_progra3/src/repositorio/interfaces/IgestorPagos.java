package repositorio.interfaces;

import modelo.implementaciones.Pago;

public interface IgestorPagos {

    void registrarPago(Pago pago);

    void procesarPagos();

}
