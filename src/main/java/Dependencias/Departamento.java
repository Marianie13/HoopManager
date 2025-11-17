package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa un departamento dentro de la organización (ej. scouting, marketing).
 */
public class Departamento {

    private final String nombre;
    private Empleado responsable;
    private final List<Empleado> integrantes;
    private final List<Proyecto> proyectosActivos;

    public Departamento(String nombre, Empleado responsable) {
        this.nombre = nombre;
        this.responsable = responsable;
        this.integrantes = new ArrayList<>();
        this.proyectosActivos = new ArrayList<>();
        if (responsable != null) {
            integrantes.add(responsable);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public Empleado getResponsable() {
        return responsable;
    }

    public void setResponsable(Empleado responsable) {
        if (responsable != null && !integrantes.contains(responsable)) {
            integrantes.add(responsable);
        }
        this.responsable = responsable;
    }

    public void agregarIntegrante(Empleado empleado) {
        if (empleado != null && !integrantes.contains(empleado)) {
            integrantes.add(empleado);
        }
    }

    public void removerIntegrante(Empleado empleado) {
        if (empleado != null && !empleado.equals(responsable)) {
            integrantes.remove(empleado);
        }
    }

    public void registrarProyecto(Proyecto proyecto) {
        if (proyecto != null && !proyectosActivos.contains(proyecto)) {
            proyectosActivos.add(proyecto);
        }
    }

    public List<Empleado> getIntegrantes() {
        return Collections.unmodifiableList(integrantes);
    }

    public List<Proyecto> getProyectosActivos() {
        return Collections.unmodifiableList(proyectosActivos);
    }

    public String generarReporte() {
        return "Departamento: " + nombre + "\n" +
               "Responsable: " + (responsable != null ? responsable.getNombreCompleto() : "N/D") + "\n" +
               "Integrantes: " + integrantes.size() + "\n" +
               "Proyectos activos: " + proyectosActivos.size();
    }
}

