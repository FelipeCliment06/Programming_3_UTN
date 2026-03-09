package modelo.implementaciones;

import excepciones.PagoException;

public class Efectivo extends Fisico{

    private double dinero_recibido;
    private double vuelto;

    public Efectivo(double monto, String nombre_del_local, String direccion, double dinero_recibido) throws PagoException {
        super(monto, nombre_del_local, direccion);
        this.dinero_recibido = dinero_recibido;
        this.vuelto = dinero_recibido-monto;
    }

    public double getDinero_recibido() {
        return dinero_recibido;
    }

    public void setDinero_recibido(double dinero_recibido) {
        this.dinero_recibido = dinero_recibido;
    }

    public double getVuelto() {
        return vuelto;
    }

    public void setVuelto(double vuelto) {
        this.vuelto = vuelto;
    }


    @Override
    public String toString() {
        return "Efectivo{" +
                "dinero_recibido=" + dinero_recibido +
                ", vuelto=" + vuelto +
                "} " + super.toString();
    }


    @Override
    public void procesarPago() throws PagoException {
        System.out.println("Pago en efectivo:" + toString()+ " procesado exitosamente");
        super.setEstadoPago(EstadoPago.Realizada);
    }
}
