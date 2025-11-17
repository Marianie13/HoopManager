package Dependencias;

import java.util.Objects;

/**
 * Representa un producto dentro del inventario (uniformes, balones, etc.).
 */
public class Producto {

    private final String sku;
    private String nombre;
    private String categoria;
    private double precioUnitario;

    public Producto(String sku, String nombre, String categoria, double precioUnitario) {
        this.sku = Objects.requireNonNull(sku, "El SKU no puede ser nulo");
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
    }

    public String getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto producto)) return false;
        return sku.equals(producto.sku);
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }

    @Override
    public String toString() {
        return nombre + " (" + sku + ") - $" + String.format("%.2f", precioUnitario);
    }
}

