package Dependencias;

import java.util.ArrayList;
import java.util.List;

/**
 * Consolida información de ingresos y egresos para un periodo.
 */
public class ReporteFinanciero {

    private final String periodo;
    private final List<Factura> facturas;
    private final List<Nomina> nominas;
    private double otrosIngresos;
    private double otrosGastos;

    public ReporteFinanciero(String periodo) {
        this.periodo = periodo;
        this.facturas = new ArrayList<>();
        this.nominas = new ArrayList<>();
    }

    public void agregarFactura(Factura factura) {
        if (factura != null) {
            facturas.add(factura);
        }
    }

    public void agregarNomina(Nomina nomina) {
        if (nomina != null) {
            nominas.add(nomina);
        }
    }

    public void registrarOtrosIngresos(double monto) {
        this.otrosIngresos += monto;
    }

    public void registrarOtrosGastos(double monto) {
        this.otrosGastos += monto;
    }

    public double calcularIngresos() {
        double ingresosFacturas = facturas.stream()
                .mapToDouble(Factura::calcularTotal)
                .sum();
        return ingresosFacturas + otrosIngresos;
    }

    public double calcularGastos() {
        double totalNominas = nominas.stream()
                .mapToDouble(Nomina::getTotalPagado)
                .sum();
        return totalNominas + otrosGastos;
    }

    public void imprimirResumen() {
        System.out.println("\n=== REPORTE FINANCIERO " + periodo + " ===");
        System.out.println("Facturas registradas: " + facturas.size());
        System.out.println("Nóminas registradas: " + nominas.size());
        System.out.println("Ingresos: $" + String.format("%.2f", calcularIngresos()));
        System.out.println("Gastos: $" + String.format("%.2f", calcularGastos()));
        System.out.println("Resultado neto: $" + String.format("%.2f",
                calcularIngresos() - calcularGastos()));
        System.out.println("========================================\n");
    }
}

