package org.example.streams.productfilter;

import java.util.List;

public class PPMain {

    static Shop shop = new Shop();

    public static void main(String[] args) {

        List<Product> productos = List.of(
                new Product("Laptop Dell", 1200.0, "Electrónica"),
                new Product("Mouse Logitech", 25.0, "Electrónica"),
                new Product("Camisa Azul", 35.0, "Ropa"),
                new Product("Zapatillas Nike", 90.0, "Ropa"),
                new Product("Auriculares Sony", 150.0, "Electrónica")
        );
        System.out.println("productos");
        productos.forEach(System.out::println);
        double precioMin = 30.0;
        List filtered = shop.filter(productos, precioMin, null, null, null);
        System.out.println("filtered by precio Min: " + precioMin);
        filtered.forEach(System.out::println);
    }
}