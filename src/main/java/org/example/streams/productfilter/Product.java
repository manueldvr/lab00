package org.example.streams.productfilter;


public class Product {

    private final String nombre;
    private final double precio;
    private final String categoria;

    public Product(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }


    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return String.format("%s ($%.2f) - %s", nombre, precio, categoria);
    }
}