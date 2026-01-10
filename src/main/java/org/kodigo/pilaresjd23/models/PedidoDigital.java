package org.kodigo.pilaresjd23.models;

public class PedidoDigital extends Pedido {
    private String correoElectronico;

    public PedidoDigital(String id, String correoElectronico) {
        super(id);
        if (correoElectronico == null || correoElectronico.trim().isEmpty() || !correoElectronico.contains("@"))
            throw new IllegalArgumentException("El correo electronico no puede ser nulo o vacio");
        this.correoElectronico = correoElectronico;
    }

    @Override
    protected String generarConfirmacion() {
        StringBuilder confirmacion = new StringBuilder();
        confirmacion.append("Pedido Digital: ")
                .append(this.getId())
                .append("\n");

        confirmacion.append("Productos: ")
                .append("\n");
        this.getProductos().forEach(producto -> confirmacion.append(producto.toString()).append("\n"));

        confirmacion.append("Estado: ")
                .append(this.getEstado()
                        .getDescripcion())
                .append("\n");

        confirmacion.append("Correo Electronico: ")
                .append(this.correoElectronico)
                .append("\n");

        confirmacion.append("Total: ")
                .append(this.calcularTotal())
                .append("\n");

        return confirmacion.toString();
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    @Override
    protected double calcularExtras() {
        return 0.0;
    }

}
