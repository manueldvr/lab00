package org.example.streams.productfilter;

import java.util.List;
import java.util.stream.Collectors;

public class Shop {

    public List<Product> filter(List<Product> productos, Double precioMin,
                                 Double precioMax,
                                 String categoria,
                                 String textoNombre) {
        // 1. Validación de entrada
        if (productos == null) {
            return List.of(); // lista vacía
        }

        return productos.stream()
                .filter(p -> precioMin == null || p.getPrecio() >= precioMin)
                .filter(p -> precioMax == null || p.getPrecio() >= precioMax)
                .filter(p -> categoria == null || categoria.equalsIgnoreCase(p.getCategoria()))
                .filter(p -> textoNombre == null || p.getNombre().equalsIgnoreCase(textoNombre))
                .collect(Collectors.toList());
    }
}