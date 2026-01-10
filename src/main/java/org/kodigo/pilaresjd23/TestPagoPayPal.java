package org.kodigo.pilaresjd23;

import org.kodigo.pilaresjd23.pagos.PagoPayPal;

public class TestPagoPayPal {
    public static void main(String[] args) {
        try {
            System.out.println("Testing Valid Payment:");
            PagoPayPal pago = new PagoPayPal("usuario@example.com");
            if (pago.getNombreMetodo().equals("PayPal")) {
                System.out.println("Nombre metodo OK");
            } else {
                System.out.println("Nombre metodo FAILED");
            }

            if (pago.procesarPago(100.0, "REF123")) {
                System.out.println("Procesar pago OK");
            } else {
                System.out.println("Procesar pago FAILED");
            }

            String comprobante = pago.obtenerComprobante();
            System.out.println("Comprobante: " + comprobante);
            if (comprobante.contains("u***@example.com")) {
                System.out.println("Masking OK");
            } else {
                System.out.println("Masking FAILED");
            }

            System.out.println("\nTesting Invalid Payment:");
            if (!pago.procesarPago(-50, "REF_BAD")) {
                System.out.println("Rechazo monto invalido OK");
            } else {
                System.out.println("Rechazo monto invalido FAILED");
            }

            System.out.println("\nTesting Invalid Constructor:");
            try {
                new PagoPayPal("invalid-email");
                System.out.println("Constructor validation FAILED");
            } catch (IllegalArgumentException e) {
                System.out.println("Constructor validation OK: " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
