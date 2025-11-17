package Dependencias;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un contrato entre la organización y un cliente/proveedor.
 */
public class Contrato {

    private final String codigo;
    private final String descripcion;
    private final LocalDate fechaFirma;
    private final LocalDate fechaVencimiento;
    private final double monto;
    private boolean activo;

    public Contrato(String codigo, String descripcion, LocalDate fechaFirma,
                    LocalDate fechaVencimiento, double monto) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fechaFirma = fechaFirma;
        this.fechaVencimiento = fechaVencimiento;
        this.monto = monto;
        this.activo = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaFirma() {
        return fechaFirma;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public double getMonto() {
        return monto;
    }

    public boolean isActivo() {
        return activo && fechaVencimiento.isAfter(LocalDate.now());
    }

    public void cancelar() {
        this.activo = false;
    }

    public String obtenerResumen() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Contrato " + codigo + " (" + descripcion + ")\n" +
               "- Monto: $" + String.format("%.2f", monto) + "\n" +
               "- Vigencia: " + fechaFirma.format(formatter) + " a " + fechaVencimiento.format(formatter) + "\n" +
               "- Estado: " + (isActivo() ? "ACTIVO" : "INACTIVO");
    }
}

