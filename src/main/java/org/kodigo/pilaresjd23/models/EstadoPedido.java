package org.kodigo.pilaresjd23.models;

public enum EstadoPedido {
    PENDIENTE("Pendiente de procesar"),
    EN_PROCESO("En Proceso de pago"),
    COMPLETADO("Completado exitosamente"),
    CANCELADO("Cancelado");

    private final String descripcion;

    EstadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
