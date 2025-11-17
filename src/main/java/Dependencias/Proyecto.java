package Dependencias;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa un proyecto deportivo (torneo, programa de desarrollo, etc.).
 */
public class Proyecto {

    private final String codigo;
    private String nombre;
    private String descripcion;
    private double presupuesto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double porcentajeAvance;
    private final List<Empleado> equipoTrabajo;

    public Proyecto(String codigo, String nombre, String descripcion,
                    double presupuesto, LocalDate fechaInicio, LocalDate fechaFin) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.presupuesto = presupuesto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.equipoTrabajo = new ArrayList<>();
        this.porcentajeAvance = 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public double getPorcentajeAvance() {
        return porcentajeAvance;
    }

    public void asignarColaborador(Empleado empleado) {
        if (empleado != null && !equipoTrabajo.contains(empleado)) {
            equipoTrabajo.add(empleado);
        }
    }

    public List<Empleado> getEquipoTrabajo() {
        return Collections.unmodifiableList(equipoTrabajo);
    }

    public void registrarAvance(double avance) {
        if (avance < 0) {
            throw new IllegalArgumentException("El avance no puede ser negativo");
        }
        this.porcentajeAvance = Math.min(100, this.porcentajeAvance + avance);
    }

    public boolean estaRetrasado() {
        return LocalDate.now().isAfter(fechaFin) && porcentajeAvance < 100;
    }

    public String generarResumen() {
        return "Proyecto " + nombre + " (" + codigo + ")\n" +
               "- Presupuesto: $" + String.format("%.2f", presupuesto) + "\n" +
               "- Equipo asignado: " + equipoTrabajo.size() + " miembros\n" +
               "- Avance: " + porcentajeAvance + "%\n" +
               "- Estado: " + (estaRetrasado() ? "RETRASADO" : "EN CURSO");
    }
}

