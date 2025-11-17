package Dependencias;

public class Presidente extends Empleado {
    
    private double bonoAnual;
    private double porcentajeAcciones;
    private final String nivelAutoridad;
    
    public Presidente(String id, String nombre, String apellido, String telefono,
                      String email, String direccion, double salarioBase,
                      double bonoAnual, double porcentajeAcciones) {
        super(id, nombre, apellido, telefono, email, direccion,
              "Presidente", salarioBase, "Dirección General");
        this.bonoAnual = bonoAnual;
        this.porcentajeAcciones = porcentajeAcciones;
        this.nivelAutoridad = "NIVEL 1 - MÁXIMA AUTORIDAD";
    }
    
    public double getBonoAnual() {
        return bonoAnual;
    }
    
    public void setBonoAnual(double bonoAnual) {
        this.bonoAnual = bonoAnual;
    }
    
    public double getPorcentajeAcciones() {
        return porcentajeAcciones;
    }
    
    public void setPorcentajeAcciones(double porcentajeAcciones) {
        this.porcentajeAcciones = porcentajeAcciones;
    }
    
    public String getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    @Override
    public double calcularSalarioTotal() {
        double bonoMensual = bonoAnual / 12d;
        return getSalarioBase() + bonoMensual;
    }
    
    @Override
    public String obtenerBeneficios() {
        return "- Automóvil ejecutivo\n" +
               "- Seguro médico internacional premium\n" +
               "- Acciones: " + porcentajeAcciones + "%\n" +
               "- Club ejecutivo\n" +
               "- 30 días de vacaciones\n" +
               "- Bono anual: $" + String.format("%.2f", bonoAnual);
    }
    
    @Override
    public String obtenerTipo() {
        return "Empleado - Presidente";
    }
    
    public void convocarJuntaDirectiva(String fecha, String tema) {
        System.out.println("\n===== CONVOCATORIA JUNTA DIRECTIVA =====");
        System.out.println("Convocado por: " + getNombreCompleto());
        System.out.println("Cargo: " + getCargo());
        System.out.println("Fecha: " + fecha);
        System.out.println("Tema: " + tema);
        System.out.println("========================================\n");
    }
    
    public void aprobarPresupuesto(String departamento, double monto) {
        System.out.println("\n[APROBACIÓN DE PRESUPUESTO]");
        System.out.println("Presidente " + getNombreCompleto() + " aprueba:");
        System.out.println("Departamento: " + departamento);
        System.out.println("Monto: $" + String.format("%.2f", monto));
        System.out.println("Estado: APROBADO ✓\n");
    }
    
    public void tomarDecisionEstrategica(String decision) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    DECISIÓN ESTRATÉGICA EJECUTIVA      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Presidente: " + getNombreCompleto());
        System.out.println("Decisión: " + decision);
        System.out.println("Autoridad: " + nivelAutoridad);
        System.out.println("Fecha: " + java.time.LocalDate.now());
        System.out.println("==========================================\n");
    }
    
    public void mostrarInformeEjecutivo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     INFORME EJECUTIVO - PRESIDENCIA ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Presidente: " + getNombreCompleto());
        System.out.println("ID: " + getId());
        System.out.println("Nivel de autoridad: " + nivelAutoridad);
        System.out.println("Salario base: $" + String.format("%.2f", getSalarioBase()));
        System.out.println("Bono anual: $" + String.format("%.2f", bonoAnual));
        System.out.println("Acciones: " + porcentajeAcciones + "%");
        System.out.println("Estado: " + (isActivo() ? "ACTIVO" : "INACTIVO"));
        System.out.println("Antigüedad: " + calcularAniosServicio() + " años");
        System.out.println("Fecha de emisión: " + java.time.LocalDateTime.now());
        System.out.println("======================================\n");
    }
}