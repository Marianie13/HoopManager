package Dependencias;

import java.util.ArrayList;
import java.util.List;

/**
 * Proceso de cálculo de nómina para los empleados registrados.
 */
public class Nomina {

    private final String periodo;
    private final List<Empleado> empleadosPagados;
    private double totalPagado;

    public Nomina(String periodo) {
        this.periodo = periodo;
        this.empleadosPagados = new ArrayList<>();
        this.totalPagado = 0;
    }

    public String getPeriodo() {
        return periodo;
    }

    public double getTotalPagado() {
        return totalPagado;
    }

    public void registrarEmpleado(Empleado empleado) {
        if (empleado != null && !empleadosPagados.contains(empleado)) {
            empleadosPagados.add(empleado);
        }
    }

    public void procesarPagos() {
        totalPagado = 0;
        for (Empleado empleado : empleadosPagados) {
            double salario = empleado.calcularSalarioTotal();
            totalPagado += salario;
            System.out.println("Pago generado para " + empleado.getNombreCompleto() +
                               " -> $" + String.format("%.2f", salario));
        }
    }

    public List<Empleado> getEmpleadosPagados() {
        return List.copyOf(empleadosPagados);
    }
}

