package Dependencias;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Maneja el stock de productos deportivos.
 */
public class Inventario {

    private final Map<Producto, Integer> stock;

    public Inventario() {
        this.stock = new HashMap<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Producto inválido o cantidad negativa");
        }
        stock.merge(producto, cantidad, Integer::sum);
    }

    public void retirarProducto(Producto producto, int cantidad) {
        Integer actual = stock.get(producto);
        if (actual == null || cantidad <= 0 || actual < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente para " + producto);
        }
        if (actual.equals(cantidad)) {
            stock.remove(producto);
        } else {
            stock.put(producto, actual - cantidad);
        }
    }

    public int consultarStock(Producto producto) {
        return stock.getOrDefault(producto, 0);
    }

    public Map<Producto, Integer> obtenerInventario() {
        return Collections.unmodifiableMap(stock);
    }

    public void imprimirInventario() {
        System.out.println("\n=== INVENTARIO ===");
        if (stock.isEmpty()) {
            System.out.println("Sin productos registrados.");
            return;
        }
        stock.forEach((producto, cantidad) ->
            System.out.println(producto + " | Cantidad: " + cantidad)
        );
    }
}

