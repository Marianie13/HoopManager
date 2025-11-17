package Dependencias;

/**
 * Representa a un Gerente intermedio dentro de la organización.
 * Extiende de Empleado e implementa las reglas de negocio correspondientes.
 */
public class Gerente extends Empleado {
    
    private String region;
    private double bonoMensual;
    private double presupuestoAnual;
    private int equiposSupervisados;
    private final String nivelAutoridad;
    
    public Gerente(String id, String nombre, String apellido, String telefono,
                   String email, String direccion, double salarioBase,
                   String region, double bonoMensual, double presupuestoAnual) {
        super(id, nombre, apellido, telefono, email, direccion,
              "Gerente", salarioBase, "Operaciones");
        this.region = region;
        this.bonoMensual = bonoMensual;
        this.presupuestoAnual = presupuestoAnual;
        this.equiposSupervisados = 0;
        this.nivelAutoridad = "NIVEL 3 - GERENCIA";
    }
    
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public double getBonoMensual() {
        return bonoMensual;
    }
    
    public void setBonoMensual(double bonoMensual) {
        this.bonoMensual = bonoMensual;
    }
    
    public double getPresupuestoAnual() {
        return presupuestoAnual;
    }
    
    public void setPresupuestoAnual(double presupuestoAnual) {
        this.presupuestoAnual = presupuestoAnual;
    }
    
    public int getEquiposSupervisados() {
        return equiposSupervisados;
    }
    
    public void incrementarEquipos() {
        equiposSupervisados++;
    }
    
    public void decrementarEquipos() {
        if (equiposSupervisados > 0) {
            equiposSupervisados--;
        }
    }
    
    public String getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    @Override
    public double calcularSalarioTotal() {
        return getSalarioBase() + bonoMensual;
    }
    
    @Override
    public String obtenerBeneficios() {
        return "- Seguro médico completo\n" +
               "- Bono mensual: $" + String.format("%.2f", bonoMensual) + "\n" +
               "- Fondo para capacitación\n" +
               "- 22 días de vacaciones\n" +
               "- Presupuesto anual: $" + String.format("%.2f", presupuestoAnual);
    }
    
    @Override
    public String obtenerTipo() {
        return "Empleado - Gerente";
    }
    
    public void aprobarProyecto(String nombreProyecto, double monto) {
        if (monto > presupuestoAnual) {
            System.out.println("El monto excede el presupuesto disponible.");
            return;
        }
        presupuestoAnual -= monto;
        System.out.println("\n===== APROBACIÓN DE PROYECTO =====");
        System.out.println("Gerente: " + getNombreCompleto());
        System.out.println("Región: " + region);
        System.out.println("Proyecto: " + nombreProyecto);
        System.out.println("Monto aprobado: $" + String.format("%.2f", monto));
        System.out.println("Presupuesto restante: $" + String.format("%.2f", presupuestoAnual));
        System.out.println("==================================\n");
    }
    
    public void evaluarEquipo(String equipo, double porcentajeCumplimiento) {
        System.out.println("\n[EVALUACIÓN DE EQUIPO]");
        System.out.println("Gerente: " + getNombreCompleto());
        System.out.println("Equipo: " + equipo);
        System.out.println("Cumplimiento: " + porcentajeCumplimiento + "%");
        if (porcentajeCumplimiento >= 90) {
            System.out.println("Resultado: Sobresaliente ⭐⭐⭐");
        } else if (porcentajeCumplimiento >= 70) {
            System.out.println("Resultado: Alineado ✅");
        } else {
            System.out.println("Resultado: Requiere plan de acción ⚠");
        }
        System.out.println("============================\n");
    }
    
    public void generarReporteGestion() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   REPORTE DE GESTIÓN - GERENCIA    ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Gerente: " + getNombreCompleto());
        System.out.println("Nivel: " + nivelAutoridad);
        System.out.println("Región: " + region);
        System.out.println("Equipos supervisados: " + equiposSupervisados);
        System.out.println("Salario total: $" + String.format("%.2f", calcularSalarioTotal()));
        System.out.println("Presupuesto anual disponible: $" + String.format("%.2f", presupuestoAnual));
        System.out.println("======================================\n");
    }
}
