package org.kodigo.pilaresjd23.pagos;

public class PagoPayPal implements ModeloPagos {

    private String email;
    private String comprobante;

    public PagoPayPal(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        this.email = email;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Procesando pago con PayPal");

        if (monto <= 0) {
            System.out.println("Monto inválido");
            return false;
        }

        // Masking the email for privacy in the receipt, showing only the first
        // character and domain
        int atIndex = this.email.indexOf("@");
        String maskedEmail = this.email.substring(0, 1) + "***" + this.email.substring(atIndex);

        comprobante = String.format("Comprobante de pago\n"
                + "PayPal: %s\n"
                + "Monto: %s\n"
                + "Referencia: %s\n", maskedEmail, monto, referencia);

        System.out.println("Pago con PayPal aprobado");
        return true;
    }

    @Override
    public String obtenerComprobante() {
        return comprobante != null ? comprobante : "No hay comprobante disponible";
    }

    @Override
    public String getNombreMetodo() {
        return "PayPal";
    }
}
