package org.kodigo.pilaresjd23.models;

public class PedidoFisico extends Pedido {
    private String direccionEnvio;

    public PedidoFisico(String id, String direccionEnvio) {
        super(id);
        if (direccionEnvio == null || direccionEnvio.trim().isEmpty())
            throw new IllegalArgumentException("La direccion de envio no puede ser nula o vacia");
        this.direccionEnvio = direccionEnvio;
    }

    @Override
    protected String generarConfirmacion() {
        StringBuilder confirmacion = new StringBuilder();

        confirmacion.append("Pedido Fisico: ").append(this.getId()).append("\n");
        confirmacion.append("Direccion de envio: ").append(this.direccionEnvio).append("\n");
        confirmacion.append("Productos: ").append("\n");
        this.getProductos().forEach(producto -> confirmacion.append(producto.toString()).append("\n"));

        confirmacion.append("Total: ").append(this.calcularTotal()).append("\n");
        confirmacion.append("Estado: ").append(this.getEstado().getDescripcion()).append("\n");
        return confirmacion.toString();
    }

    @Override
    protected double calcularExtras() {

        double pesoTotal = this.getProductos()
                                .stream()
                                .mapToDouble(Producto::getPeso)
                                .sum();
                            
        double costoEnvio = pesoTotal * 0.5;
        return Math.max(costoEnvio, 5.0);
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }
}
