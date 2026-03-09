import modelo.implementaciones.Criptomoneda;
import modelo.implementaciones.Efectivo;

import modelo.implementaciones.Paypal;
import modelo.implementaciones.Tarjeta;
import repositorio.implementaciones.GestorPagos;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        GestorPagos gestorPagos=new GestorPagos();

        Efectivo efectivo1=new Efectivo(999, "kiosco1","luro 2055",1000);
        Efectivo efectivo2=new Efectivo(789, "kiosco2","santa fe 1664",789);
        Tarjeta tarjeta1=new Tarjeta(2000, "kiosco3", "cordoba 3355", "123456789", LocalDate.of(2027,2,10));
        Tarjeta tarjeta2=new Tarjeta(5000, "kiosco4", "cordoba 1234", "987654321", LocalDate.of(2026,2,10));
        Paypal paypal1=new Paypal(2000,"ejemplo@gmail.com");
        Paypal paypal2=new Paypal(30000,"ejemplo2@gmail.com");
        Criptomoneda criptomoneda1=new Criptomoneda(20,"12345");
        Criptomoneda criptomoneda2=new Criptomoneda(2000000,"5493085");

        try {
            gestorPagos.registrarPago(efectivo1);
            gestorPagos.registrarPago(efectivo2);
            gestorPagos.registrarPago(tarjeta1);
            gestorPagos.registrarPago(tarjeta2);
            gestorPagos.registrarPago(paypal1);
            gestorPagos.registrarPago(paypal2);
            gestorPagos.registrarPago(criptomoneda1);
            gestorPagos.registrarPago(criptomoneda2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        gestorPagos.procesarPagos();

    }
}