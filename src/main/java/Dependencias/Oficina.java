package Dependencias;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Oficina física donde opera un departamento específico.
 */
public class Oficina {

    private final String nombre;
    private final String direccion;
    private final Departamento departamentoPrincipal;
    private final List<Empleado> personalAsignado;

    public Oficina(String nombre, String direccion, Departamento departamentoPrincipal) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.departamentoPrincipal = departamentoPrincipal;
        this.personalAsignado = new ArrayList<>(departamentoPrincipal.getIntegrantes());
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public Departamento getDepartamentoPrincipal() {
        return departamentoPrincipal;
    }

    public void asignarEmpleado(Empleado empleado) {
        if (!personalAsignado.contains(empleado)) {
            personalAsignado.add(empleado);
        }
    }

    public List<Empleado> getPersonalAsignado() {
        return Collections.unmodifiableList(personalAsignado);
    }
}

