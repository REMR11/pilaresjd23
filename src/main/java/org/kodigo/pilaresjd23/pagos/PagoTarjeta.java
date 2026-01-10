package org.kodigo.pilaresjd23.pagos;

public class PagoTarjeta implements ModeloPagos {

    private String numeroTarjeta;
    private String comprobante;

    public PagoTarjeta(String numeroTarjeta) {
        if (numeroTarjeta == null || numeroTarjeta.length() != 16) {
            throw new IllegalArgumentException("Número de tarjeta inválido (debe tener 16 dígitos)");
        }
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Procesando pago con tarjeta");

        if(monto<=0){
            System.out.println("Monto invalido");
            return false;
        }

        String TarjetaOcultada = this.numeroTarjeta.substring(0, 4) + "********" + this.numeroTarjeta.substring(12);
        comprobante = String.format("Comprobante de pago\n"
        + "Tarjeta: %s\n"
        + "Monto: %s\n"
        + "Referencia: %s\n"
        , TarjetaOcultada, monto, referencia);

        System.out.println("Pago con tarjeta aprobado");
        return true;
    }

    @Override
    public String obtenerComprobante() {
        return comprobante != null ? comprobante : "No hay comprobante disponible";
    }

    @Override
    public String getNombreMetodo() {
        return "Tarjeta de Crédito/Débito";
    }

}
