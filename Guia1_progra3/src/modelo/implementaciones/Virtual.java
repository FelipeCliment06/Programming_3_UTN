package modelo.implementaciones;

import excepciones.PagoException;

public abstract class Virtual extends Pago{


    public Virtual(double monto) throws PagoException {
        super(monto);
    }

    @Override
    public String toString() {
        return "Virtual{} " + super.toString();
    }
}
