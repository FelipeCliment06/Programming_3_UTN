package modelo.implementaciones;

import excepciones.PagoException;
import modelo.interfaces.Ipago;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public abstract class Pago implements Ipago {
    private UUID numTransaccion;
    private double monto;
    private LocalDateTime hora;
    private EstadoPago estadoPago;

    public Pago( double monto) throws PagoException {
        if(monto<=0){
            throw new PagoException("monto ingresado invalido");
        }
        this.monto = monto;
        this.numTransaccion = UUID.randomUUID();
        this.hora=LocalDateTime.now();
        this.estadoPago=EstadoPago.Pendiente;
    }


    @Override
    public double getMonto() {
        return monto;
    }

    public UUID getNumTransaccion() {
        return numTransaccion;
    }

    public LocalDateTime getHora() {
        return hora;
    }

    public EstadoPago getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pago pago = (Pago) o;
        return  Objects.equals(numTransaccion, pago.numTransaccion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numTransaccion);
    }

    @Override
    public String toString() {
        return "Pago{" +
                "numTransaccion=" + numTransaccion +
                ", monto=" + monto +
                ", hora=" + hora +
                '}';
    }
}
