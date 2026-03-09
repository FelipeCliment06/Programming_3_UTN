package modelo.implementaciones;

import excepciones.PagoException;

public abstract class Fisico extends Pago{

    private String nombre_del_local;
    private String direccion;


    public Fisico(double monto, String nombre_del_local, String direccion) throws PagoException {
        super(monto);
        this.nombre_del_local = nombre_del_local;
        this.direccion = direccion;
    }

    public String getNombre_del_local() {
        return nombre_del_local;
    }

    public void setNombre_del_local(String nombre_del_local) {
        this.nombre_del_local = nombre_del_local;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Fisico{" +
                "nombre_del_local='" + nombre_del_local + '\'' +
                ", direccion='" + direccion + '\'' +
                "} " + super.toString();
    }


}
