package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Cliente extends ActorEmpresa {

    private String categoria; // Patrocinador, Abonado, Corporativo, etc.
    private String tipoRelacion; // Marketing, Logística, Servicios
    private final List<Contrato> contratosVigentes;

    public Cliente(String id, String nombre, String apellido, String telefono,
                   String email, String direccion, String categoria, String tipoRelacion) {
        super(id, nombre, apellido, telefono, email, direccion);
        this.categoria = categoria;
        this.tipoRelacion = tipoRelacion;
        this.contratosVigentes = new ArrayList<>();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTipoRelacion() {
        return tipoRelacion;
    }

    public void setTipoRelacion(String tipoRelacion) {
        this.tipoRelacion = tipoRelacion;
    }

    public void agregarContrato(Contrato contrato) {
        if (contrato != null) {
            contratosVigentes.add(contrato);
        }
    }

    public List<Contrato> getContratosVigentes() {
        return Collections.unmodifiableList(contratosVigentes);
    }

    @Override
    public String obtenerInformacion() {
        return "Categoría: " + categoria + "\n" +
               "Tipo de relación: " + tipoRelacion + "\n" +
               "Contratos activos: " + contratosVigentes.size();
    }

    @Override
    public String obtenerTipo() {
        return "Cliente";
    }
}

