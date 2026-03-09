package modelo.implementaciones;

import excepciones.PagoException;
import excepciones.ValidarFechaExpired;

import java.time.LocalDate;

public class Tarjeta extends Fisico{

    private String numTarjeta;
    private LocalDate vencimiento;

    public Tarjeta(double monto, String nombre_del_local, String direccion, String numTarjeta, LocalDate vencimiento) throws PagoException, ValidarFechaExpired {
        if(vencimiento.isBefore(LocalDate.now())){
            throw new ValidarFechaExpired("la tarjeta ya expiro");
        }
        super(monto, nombre_del_local, direccion);
        this.numTarjeta = numTarjeta;
        this.vencimiento = vencimiento;
    }

    public String getNumTarjeta() {
        return numTarjeta;
    }

    public void setNumTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    public LocalDate getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(LocalDate vencimiento) {
        this.vencimiento = vencimiento;
    }

    @Override
    public String toString() {
        return "Tarjeta{" +
                "numTarjeta='" + numTarjeta + '\'' +
                ", vencimiento=" + vencimiento +
                "} " + super.toString();
    }

    @Override
    public void procesarPago() throws PagoException {
        System.out.println("Pago con tarjeta: " + toString()+ "procesado con exito");
        super.setEstadoPago(EstadoPago.Realizada);
    }
}
