package modelo.implementaciones;

import excepciones.PagoException;

public class Criptomoneda extends Virtual{

    private String wallet_id;

    public Criptomoneda(double monto, String wallet_id) throws PagoException {
        super(monto);
        this.wallet_id = wallet_id;
    }

    public String getWallet_id() {
        return wallet_id;
    }

    @Override
    public String toString() {
        return "Criptomoneda{" +
                "wallet_id='" + wallet_id + '\'' +
                "} " + super.toString();
    }


    @Override
    public void procesarPago() throws PagoException {
        System.out.println("Pago con cripto: "+toString()+" procesado exitosamente");
    }


}
