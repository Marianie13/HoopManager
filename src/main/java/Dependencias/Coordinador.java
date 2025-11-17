package Dependencias;

/**
 * Clase concreta que representa a un Coordinador de la organización
 * Hereda de Empleado e implementa sus métodos abstractos
 * Demuestra HERENCIA y POLIMORFISMO
 */
public class Coordinador extends Empleado {
    
    // Atributos específicos del Coordinador - ENCAPSULAMIENTO
    private String areaCoordinacion;
    private int numeroProyectosActivos;
    private double bonoProductividad;
    private String nivelAutoridad;
    
    // Constructor
    public Coordinador(String id, String nombre, String apellido, String telefono,
                      String email, String direccion, double salarioBase,
                      String areaCoordinacion, double bonoProductividad) {
        // Llama al constructor de Empleado
        super(id, nombre, apellido, telefono, email, direccion,
              "Coordinador", salarioBase, areaCoordinacion);
        
        this.areaCoordinacion = areaCoordinacion;
        this.numeroProyectosActivos = 0;
        this.bonoProductividad = bonoProductividad;
        this.nivelAutoridad = "NIVEL 4 - COORDINACIÓN";
    }
    
    // Getters y Setters
    public String getAreaCoordinacion() {
        return areaCoordinacion;
    }
    
    public void setAreaCoordinacion(String areaCoordinacion) {
        this.areaCoordinacion = areaCoordinacion;
    }
    
    public int getNumeroProyectosActivos() {
        return numeroProyectosActivos;
    }
    
    public void setNumeroProyectosActivos(int numeroProyectosActivos) {
        this.numeroProyectosActivos = numeroProyectosActivos;
    }
    
    public double getBonoProductividad() {
        return bonoProductividad;
    }
    
    public void setBonoProductividad(double bonoProductividad) {
        this.bonoProductividad = bonoProductividad;
    }
    
    public String getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    // Implementación de métodos abstractos de Empleado - POLIMORFISMO
    @Override
    public double calcularSalarioTotal() {
        // El Coordinador recibe: salario base + bono por productividad
        return getSalarioBase() + bonoProductividad;
    }
    
    @Override
    public String obtenerBeneficios() {
        return "- Seguro médico estándar\n" +
               "- Bono por productividad: $" + bonoProductividad + "\n" +
               "- 20 días de vacaciones pagadas\n" +
               "- Capacitación técnica\n" +
               "- Horario flexible\n" +
               "- Trabajo remoto parcial (2 días/semana)";
    }
    
    // Sobrescribe el método de ActorEmpresa - POLIMORFISMO
    @Override
    public String obtenerTipo() {
        return "Empleado - Coordinador";
    }
    
    // Métodos específicos del Coordinador
    public void coordinarActividad(String nombreActividad, String fechaInicio, String equipoInvolucrado) {
        System.out.println("\n===== COORDINACIÓN DE ACTIVIDAD =====");
        System.out.println("Coordinador: " + getNombreCompleto());
        System.out.println("Área: " + areaCoordinacion);
        System.out.println("Actividad: " + nombreActividad);
        System.out.println("Fecha inicio: " + fechaInicio);
        System.out.println("Equipo: " + equipoInvolucrado);
        System.out.println("Estado: EN PROGRESO ⚙");
        System.out.println("=====================================\n");
    }
    
    public void asignarTarea(String empleado, String tarea, String prioridad) {
        System.out.println("\n[ASIGNACIÓN DE TAREA]");
        System.out.println("Coordinador: " + getNombreCompleto());
        System.out.println("Asignado a: " + empleado);
        System.out.println("Tarea: " + tarea);
        System.out.println("Prioridad: " + prioridad.toUpperCase());
        
        // Muestra un icono según la prioridad
        if (prioridad.equalsIgnoreCase("alta")) {
            System.out.println("⚠️ URGENTE - Requiere atención inmediata");
        } else if (prioridad.equalsIgnoreCase("media")) {
            System.out.println("📋 NORMAL - Completar en tiempo estándar");
        } else {
            System.out.println("📝 BAJA - Sin urgencia");
        }
        System.out.println("=====================\n");
    }
    
    public void generarReporteProgreso() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║    REPORTE DE PROGRESO - " + areaCoordinacion.toUpperCase());
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("Coordinador: " + getNombreCompleto());
        System.out.println("Nivel: " + nivelAutoridad);
        System.out.println("Proyectos activos: " + numeroProyectosActivos);
        System.out.println("Experiencia: " + calcularAniosServicio() + " años");
        System.out.println("Salario mensual: $" + String.format("%.2f", calcularSalarioTotal()));
        System.out.println("════════════════════════════════════════\n");
    }
    
    public void agregarProyecto(String nombreProyecto) {
        this.numeroProyectosActivos++;
        System.out.println("\n[PROYECTO AGREGADO]");
        System.out.println("Coordinador: " + getNombreCompleto());
        System.out.println("Proyecto: " + nombreProyecto);
        System.out.println("Total proyectos activos: " + numeroProyectosActivos);
        System.out.println("===================\n");
    }
    
    public void finalizarProyecto(String nombreProyecto) {
        if (this.numeroProyectosActivos > 0) {
            this.numeroProyectosActivos--;
            System.out.println("\n[PROYECTO FINALIZADO] ✓");
            System.out.println("Coordinador: " + getNombreCompleto());
            System.out.println("Proyecto: " + nombreProyecto);
            System.out.println("Estado: COMPLETADO");
            System.out.println("Proyectos restantes: " + numeroProyectosActivos);
            System.out.println("======================\n");
        } else {
            System.out.println("\nNo hay proyectos activos para finalizar.\n");
        }
    }
    
    public void solicitarRecursos(String recurso, int cantidad) {
        System.out.println("\n╔═════════════════════════════════════╗");
        System.out.println("║    SOLICITUD DE RECURSOS            ║");
        System.out.println("╚═════════════════════════════════════╝");
        System.out.println("Solicitante: " + getNombreCompleto());
        System.out.println("Área: " + areaCoordinacion);
        System.out.println("Recurso: " + recurso);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Estado: ENVIADO A GERENCIA");
        System.out.println("=======================================\n");
    }
    
    public void realizarSeguimiento(String proyecto, int porcentajeAvance) {
        System.out.println("\n===== SEGUIMIENTO DE PROYECTO =====");
        System.out.println("Coordinador: " + getNombreCompleto());
        System.out.println("Proyecto: " + proyecto);
        System.out.println("Avance: " + porcentajeAvance + "%");
        
        // Barra de progreso visual
        System.out.print("Progreso: [");
        int barras = porcentajeAvance / 10;
        for (int i = 0; i < 10; i++) {
            if (i < barras) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("]");
        
        // Estado según el avance
        if (porcentajeAvance >= 80) {
            System.out.println("Estado: CASI COMPLETO ✓");
        } else if (porcentajeAvance >= 50) {
            System.out.println("Estado: EN BUEN CAMINO ↗");
        } else if (porcentajeAvance >= 25) {
            System.out.println("Estado: EN PROGRESO →");
        } else {
            System.out.println("Estado: INICIANDO ⚙");
        }
        System.out.println("===================================\n");
    }
}