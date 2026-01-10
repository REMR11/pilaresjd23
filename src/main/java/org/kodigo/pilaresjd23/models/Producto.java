package org.kodigo.pilaresjd23.models;  

public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private double peso;

    public Producto(String id, String nombre, double precio, double peso) {
        if (id == null)
            throw new IllegalArgumentException("El id no puede ser nulo");
        this.id = id;
        if (nombre == null)
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        this.nombre = nombre;
        if (precio < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo");
        this.precio = precio;
        if (peso < 0)
            throw new IllegalArgumentException("El peso no puede ser negativo");
        this.peso = peso;
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f%s",
                nombre,
                precio,
                esDigital() ? " (digital)" : String.format(" - %.2f kg", peso));
    }

    public boolean esDigital() {
        return peso == 0;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public double getPeso() {
        return peso;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

}
