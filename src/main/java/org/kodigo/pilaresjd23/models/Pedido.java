package org.kodigo.pilaresjd23.models;

import java.util.ArrayList;
import java.util.List;

public abstract class Pedido {
    private String id;
    private List<Producto> productos;
    private EstadoPedido estado;

    /**
     * Constructor que inicializa el pedido con un id y un estado PENDIENTE
     * @param id el id del pedido
     */
    public Pedido(String id) {
        if (id == null||id.trim().isEmpty())
            throw new IllegalArgumentException("El id no puede ser nulo o vacio");
        this.id = id;

        this.productos = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
    }


    /**
     * Agrega un producto al pedido
     * @param producto el producto a agregar
     * @throws IllegalArgumentException si el producto es nulo o su precio es menor o igual a 0
     */
    public void agregarProducto(Producto producto) {
        if(producto==null || producto.getPrecio()<=0)
            throw new IllegalArgumentException("El producto no puede ser nulo");
        this.productos.add(producto);
    }

    public final double calcularTotal() {
        double subtotal = this.productos.stream().mapToDouble(Producto::getPrecio).sum();
        double extras = calcularExtras();
        double descuento = aplicarDescuentos(subtotal + extras);
        
        return subtotal + extras - descuento;
   }


   /**
     * POLIMORFISMO: Cada pedido genera su confirmación apropiada
     */
    protected abstract String generarConfirmacion();
    
    /**
     * ABSTRACCIÓN: Cada tipo de pedido tiene diferentes costos extras
     * - Físico: envío
     * - Digital: ninguno
     * - Mixto: envío parcial
     */
    protected abstract double calcularExtras();

    /**
     * Lógica de negocio: descuentos simples
     * En un sistema real, esto podría ser una Strategy
     */
    private double aplicarDescuentos(double monto) {
        if (monto > 100) {
            return monto * 0.10; // 10% descuento en compras > $100
        }
        return 0;
    }

    /**
     * ABSTRACCIÓN: Cada tipo de pedido tiene diferentes productos
     * @return una copia de la lista de productos
     */
    protected List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }


    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }


    public EstadoPedido getEstado() {
        return estado;
    }


    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
    

    


    
}
