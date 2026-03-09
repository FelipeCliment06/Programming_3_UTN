package modelo.implementaciones;

import excepciones.PagoException;

public class Paypal extends Virtual{

    protected String email;

    public Paypal(double monto, String email) throws PagoException {
        super(monto);
        this.email = email;
    }

    @Override
    public String toString() {
        return "Paypal{" +
                "email='" + email + '\'' +
                "} " + super.toString();
    }


    @Override
    public void procesarPago() throws PagoException {
        System.out.println("Pago con paypal"+ toString()+ " procesado exitosamente");
        super.setEstadoPago(EstadoPago.Realizada);
    }
}
