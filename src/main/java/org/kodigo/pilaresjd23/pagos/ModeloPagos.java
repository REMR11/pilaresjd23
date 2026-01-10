package org.kodigo.pilaresjd23.pagos;

public interface ModeloPagos {
    boolean procesarPago(double monto, String referencia);
    String obtenerComprobante();
    String getNombreMetodo();

}
