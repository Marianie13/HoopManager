package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa una región geográfica que agrupa múltiples sucursales.
 */
public class Region {

    private final String nombre;
    private final List<Sucursal> sucursales;

    public Region(String nombre) {
        this.nombre = nombre;
        this.sucursales = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarSucursal(Sucursal sucursal) {
        if (sucursal != null) {
            sucursales.add(sucursal);
        }
    }

    public List<Sucursal> getSucursales() {
        return Collections.unmodifiableList(sucursales);
    }

    public int contarEmpleados() {
        return sucursales.stream()
            .flatMap(sucursal -> sucursal.getOficinas().stream())
            .mapToInt(oficina -> oficina.getPersonalAsignado().size())
            .sum();
    }

    public void imprimirResumen() {
        System.out.println("\n=== REGIÓN " + nombre.toUpperCase() + " ===");
        System.out.println("Sucursales: " + sucursales.size());
        System.out.println("Total de empleados: " + contarEmpleados());
    }
}

