package Dependencias;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa una factura emitida a un cliente.
 */
public class Factura {

    private static class LineaFactura {
        private final Producto producto;
        private final int cantidad;

        LineaFactura(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }

        double calcularSubtotal() {
            return producto.getPrecioUnitario() * cantidad;
        }

        @Override
        public String toString() {
            return producto.getNombre() + " x" + cantidad +
                   " = $" + String.format("%.2f", calcularSubtotal());
        }
    }

    private final String folio;
    private final Cliente cliente;
    private final LocalDate fechaEmision;
    private final List<LineaFactura> lineas;

    public Factura(String folio, Cliente cliente) {
        this.folio = folio;
        this.cliente = cliente;
        this.fechaEmision = LocalDate.now();
        this.lineas = new ArrayList<>();
    }

    public String getFolio() {
        return folio;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Producto inválido");
        }
        lineas.add(new LineaFactura(producto, cantidad));
    }

    public double calcularTotal() {
        return lineas.stream()
            .mapToDouble(LineaFactura::calcularSubtotal)
            .sum();
    }

    public void imprimirFactura() {
        System.out.println("\n===== FACTURA #" + folio + " =====");
        System.out.println("Cliente: " + cliente.getNombreCompleto());
        System.out.println("Fecha: " + fechaEmision);
        lineas.forEach(linea -> System.out.println(" - " + linea));
        System.out.println("TOTAL: $" + String.format("%.2f", calcularTotal()));
        System.out.println("============================\n");
    }
}

