package Dependencias;

/**
 * Clase concreta que representa a un Director de la organización
 * Hereda de Empleado e implementa sus métodos abstractos
 * Demuestra HERENCIA y POLIMORFISMO
 */
public class Director extends Empleado {
    
    // Atributos específicos del Director - ENCAPSULAMIENTO
    private String areaResponsabilidad;
    private double bonoDesempenio;
    private int numeroEmpleadosACargo;
    private String nivelAutoridad;
    
    // Constructor
    public Director(String id, String nombre, String apellido, String telefono,
                   String email, String direccion, double salarioBase,
                   String areaResponsabilidad, double bonoDesempenio) {
        // Llama al constructor de Empleado
        super(id, nombre, apellido, telefono, email, direccion,
              "Director", salarioBase, areaResponsabilidad);
        
        this.areaResponsabilidad = areaResponsabilidad;
        this.bonoDesempenio = bonoDesempenio;
        this.numeroEmpleadosACargo = 0;
        this.nivelAutoridad = "NIVEL 2 - ALTA DIRECCIÓN";
    }
    
    // Getters y Setters
    public String getAreaResponsabilidad() {
        return areaResponsabilidad;
    }
    
    public void setAreaResponsabilidad(String areaResponsabilidad) {
        this.areaResponsabilidad = areaResponsabilidad;
    }
    
    public double getBonoDesempenio() {
        return bonoDesempenio;
    }
    
    public void setBonoDesempenio(double bonoDesempenio) {
        this.bonoDesempenio = bonoDesempenio;
    }
    
    public int getNumeroEmpleadosACargo() {
        return numeroEmpleadosACargo;
    }
    
    public void setNumeroEmpleadosACargo(int numeroEmpleadosACargo) {
        this.numeroEmpleadosACargo = numeroEmpleadosACargo;
    }
    
    public String getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    // Implementación de métodos abstractos de Empleado - POLIMORFISMO
    @Override
    public double calcularSalarioTotal() {
        // El Director recibe: salario base + bono de desempeño
        return getSalarioBase() + bonoDesempenio;
    }
    
    @Override
    public String obtenerBeneficios() {
        return "- Automóvil ejecutivo asignado\n" +
               "- Seguro médico premium\n" +
               "- Bono por desempeño: $" + bonoDesempenio + "\n" +
               "- Club deportivo\n" +
               "- 25 días de vacaciones pagadas\n" +
               "- Capacitación internacional\n" +
               "- Presupuesto para conferencias";
    }
    
    // Sobrescribe el método de ActorEmpresa - POLIMORFISMO
    @Override
    public String obtenerTipo() {
        return "Empleado - Director";
    }
    
    // Métodos específicos del Director
    public void asignarProyecto(String nombreProyecto, String equipoAsignado) {
        System.out.println("\n===== ASIGNACIÓN DE PROYECTO =====");
        System.out.println("Director: " + getNombreCompleto());
        System.out.println("Área: " + areaResponsabilidad);
        System.out.println("Proyecto: " + nombreProyecto);
        System.out.println("Equipo asignado: " + equipoAsignado);
        System.out.println("Estado: ASIGNADO ✓");
        System.out.println("==================================\n");
    }
    
    public void evaluarDesempenio(String nombreEmpleado, double calificacion) {
        System.out.println("\n[EVALUACIÓN DE DESEMPEÑO]");
        System.out.println("Evaluador: " + getNombreCompleto());
        System.out.println("Cargo: " + getCargo());
        System.out.println("Empleado evaluado: " + nombreEmpleado);
        System.out.println("Calificación: " + calificacion + "/10.0");
        
        if (calificacion >= 8.0) {
            System.out.println("Resultado: EXCELENTE ⭐⭐⭐");
        } else if (calificacion >= 6.0) {
            System.out.println("Resultado: SATISFACTORIO ⭐⭐");
        } else {
            System.out.println("Resultado: REQUIERE MEJORA ⭐");
        }
        System.out.println("===============================\n");
    }
    
    public void solicitarPresupuesto(String concepto, double monto) {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║     SOLICITUD DE PRESUPUESTO          ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("Solicitante: " + getNombreCompleto());
        System.out.println("Área: " + areaResponsabilidad);
        System.out.println("Concepto: " + concepto);
        System.out.println("Monto solicitado: $" + String.format("%.2f", monto));
        System.out.println("Estado: PENDIENTE DE APROBACIÓN");
        System.out.println("=========================================\n");
    }
    
    public void generarReporteArea() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      REPORTE DE ÁREA - " + areaResponsabilidad.toUpperCase());
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Director a cargo: " + getNombreCompleto());
        System.out.println("Nivel de autoridad: " + nivelAutoridad);
        System.out.println("Empleados bajo supervisión: " + numeroEmpleadosACargo);
        System.out.println("Años de experiencia: " + calcularAniosServicio());
        System.out.println("Salario mensual: $" + String.format("%.2f", calcularSalarioTotal()));
        System.out.println("══════════════════════════════════════════════\n");
    }
    
    public void dirigirReunion(String tema, String fecha, String participantes) {
        System.out.println("\n========== REUNIÓN DE ÁREA ==========");
        System.out.println("Dirigida por: " + getNombreCompleto());
        System.out.println("Área: " + areaResponsabilidad);
        System.out.println("Tema: " + tema);
        System.out.println("Fecha: " + fecha);
        System.out.println("Participantes: " + participantes);
        System.out.println("=====================================\n");
    }
    
    public void agregarEmpleadoACargo() {
        this.numeroEmpleadosACargo++;
        System.out.println("Se agregó un empleado. Total bajo supervisión: " + numeroEmpleadosACargo);
    }
    
    public void removerEmpleadoACargo() {
        if (this.numeroEmpleadosACargo > 0) {
            this.numeroEmpleadosACargo--;
            System.out.println("Se removió un empleado. Total bajo supervisión: " + numeroEmpleadosACargo);
        } else {
            System.out.println("No hay empleados para remover.");
        }
    }
}
