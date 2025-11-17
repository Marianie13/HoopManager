package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Proveedor extends ActorEmpresa {
    
    private String empresa;
    private final List<String> productosSuministrados;
    private boolean activo;
    
    public Proveedor(String id, String nombre, String apellido, String telefono,
                     String email, String direccion, String empresa) {
        super(id, nombre, apellido, telefono, email, direccion);
        this.empresa = empresa;
        this.productosSuministrados = new ArrayList<>();
        this.activo = true;
    }
    
    public String getEmpresa() {
        return empresa;
    }
    
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void desactivar() {
        this.activo = false;
    }
    
    public void reactivar() {
        this.activo = true;
    }
    
    public void agregarProducto(String producto) {
        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException("El producto no puede estar vacío");
        }
        productosSuministrados.add(producto);
    }
    
    public boolean eliminarProducto(String producto) {
        return productosSuministrados.remove(producto);
    }
    
    public List<String> getProductosSuministrados() {
        return Collections.unmodifiableList(productosSuministrados);
    }
    
    @Override
    public String obtenerInformacion() {
        return "Empresa: " + empresa + "\n" +
               "Productos: " + (productosSuministrados.isEmpty() ? "N/D" : productosSuministrados) + "\n" +
               "Estado: " + (activo ? "Activo" : "Inactivo");
    }
    
    @Override
    public String obtenerTipo() {
        return "Proveedor";
    }
}
