package Dependencias;

/**
 * Clase concreta que representa a un Empleado Operativo de la organización
 * Hereda de Empleado e implementa sus métodos abstractos
 * Es el nivel base de la jerarquía de empleados
 * Demuestra HERENCIA y POLIMORFISMO
 */
public class EmpleadoOperativo extends Empleado {
    
    // Atributos específicos del Empleado Operativo - ENCAPSULAMIENTO
    private String especialidad;
    private String turno;
    private boolean tiempoCompleto;
    private double horasExtras;
    private double tarifaHoraExtra;
    private String nivelAutoridad;
    
    // Constructor
    public EmpleadoOperativo(String id, String nombre, String apellido, String telefono,
                            String email, String direccion, double salarioBase,
                            String especialidad, String departamento, String turno,
                            boolean tiempoCompleto) {
        // Llama al constructor de Empleado
        super(id, nombre, apellido, telefono, email, direccion,
              "Empleado Operativo", salarioBase, departamento);
        
        this.especialidad = especialidad;
        this.turno = turno;
        this.tiempoCompleto = tiempoCompleto;
        this.horasExtras = 0.0;
        recalcularTarifaHoraExtra();
        this.nivelAutoridad = "NIVEL 5 - OPERATIVO";
    }
    
    @Override
    public void setSalarioBase(double salarioBase) {
        super.setSalarioBase(salarioBase);
        recalcularTarifaHoraExtra();
    }
    
    private void recalcularTarifaHoraExtra() {
        this.tarifaHoraExtra = (getSalarioBase() / 160d) * 1.5;
    }
    
    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public String getTurno() {
        return turno;
    }
    
    public void setTurno(String turno) {
        this.turno = turno;
    }
    
    public boolean isTiempoCompleto() {
        return tiempoCompleto;
    }
    
    public void setTiempoCompleto(boolean tiempoCompleto) {
        this.tiempoCompleto = tiempoCompleto;
    }
    
    public double getHorasExtras() {
        return horasExtras;
    }
    
    public void setHorasExtras(double horasExtras) {
        if (horasExtras < 0) {
            throw new IllegalArgumentException("Las horas extras no pueden ser negativas");
        }
        this.horasExtras = horasExtras;
    }
    
    public double getTarifaHoraExtra() {
        return tarifaHoraExtra;
    }
    
    public void setTarifaHoraExtra(double tarifaHoraExtra) {
        if (tarifaHoraExtra < 0) {
            throw new IllegalArgumentException("La tarifa de hora extra no puede ser negativa");
        }
        this.tarifaHoraExtra = tarifaHoraExtra;
    }
    
    public String getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    // Implementación de métodos abstractos de Empleado - POLIMORFISMO
    @Override
    public double calcularSalarioTotal() {
        // El Empleado Operativo recibe: salario base + pago por horas extras
        double pagoHorasExtras = horasExtras * tarifaHoraExtra;
        return getSalarioBase() + pagoHorasExtras;
    }
    
    @Override
    public String obtenerBeneficios() {
        String beneficios = "- Seguro médico básico\n" +
                           "- 15 días de vacaciones pagadas\n" +
                           "- Uniformes proporcionados\n" +
                           "- Capacitación en el puesto\n";
        
        if (tiempoCompleto) {
            beneficios += "- Aguinaldo\n";
            beneficios += "- Prima vacacional\n";
            beneficios += "- Bono de puntualidad";
        } else {
            beneficios += "- Pago proporcional a horas trabajadas";
        }
        
        return beneficios;
    }
    
    // Sobrescribe el método de ActorEmpresa - POLIMORFISMO
    @Override
    public String obtenerTipo() {
        return "Empleado - Operativo";
    }
    
    // Métodos específicos del Empleado Operativo
    public void registrarHorasExtras(double horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas registradas deben ser mayores que cero");
        }
        this.horasExtras += horas;
        double pagoExtra = horas * tarifaHoraExtra;
        
        System.out.println("\n===== REGISTRO DE HORAS EXTRAS =====");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Horas registradas: " + horas);
        System.out.println("Tarifa hora extra: $" + String.format("%.2f", tarifaHoraExtra));
        System.out.println("Pago adicional: $" + String.format("%.2f", pagoExtra));
        System.out.println("Total horas extras acumuladas: " + this.horasExtras);
        System.out.println("====================================\n");
    }
    
    public void reiniciarHorasExtras() {
        System.out.println("\n[REINICIO DE HORAS EXTRAS]");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("Horas extras pagadas: " + horasExtras);
        System.out.println("Monto total pagado: $" + String.format("%.2f", horasExtras * tarifaHoraExtra));
        this.horasExtras = 0.0;
        System.out.println("Contador reiniciado ✓");
        System.out.println("==========================\n");
    }
    
    public void marcarAsistencia(String fecha, String horaEntrada, String horaSalida) {
        System.out.println("\n===== REGISTRO DE ASISTENCIA =====");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("ID: " + getId());
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora entrada: " + horaEntrada);
        System.out.println("Hora salida: " + horaSalida);
        System.out.println("Turno: " + turno);
        System.out.println("Estado: PRESENTE ✓");
        System.out.println("==================================\n");
    }
    
    public void solicitarCambioTurno(String turnoActual, String turnoSolicitado, String motivo) {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║    SOLICITUD DE CAMBIO DE TURNO       ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Turno actual: " + turnoActual);
        System.out.println("Turno solicitado: " + turnoSolicitado);
        System.out.println("Motivo: " + motivo);
        System.out.println("Estado: PENDIENTE DE APROBACIÓN");
        System.out.println("=========================================\n");
    }
    
    public void realizarTarea(String nombreTarea, int duracionMinutos) {
        System.out.println("\n[EJECUCIÓN DE TAREA]");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Tarea: " + nombreTarea);
        System.out.println("Duración estimada: " + duracionMinutos + " minutos");
        System.out.println("Estado: EN EJECUCIÓN ⚙");
        System.out.println("====================\n");
    }
    
    public void completarTarea(String nombreTarea, boolean exitosa) {
        System.out.println("\n[TAREA COMPLETADA]");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("Tarea: " + nombreTarea);
        
        if (exitosa) {
            System.out.println("Resultado: EXITOSA ✓✓✓");
            System.out.println("Calidad: Cumple con los estándares");
        } else {
            System.out.println("Resultado: REQUIERE REVISIÓN ⚠");
            System.out.println("Acción: Supervisor notificado");
        }
        System.out.println("===================\n");
    }
    
    public void reportarIncidente(String tipoIncidente, String descripcion, String gravedad) {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║        REPORTE DE INCIDENTE           ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("Reportado por: " + getNombreCompleto());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Tipo: " + tipoIncidente);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Gravedad: " + gravedad.toUpperCase());
        System.out.println("Fecha/Hora: " + java.time.LocalDateTime.now());
        
        if (gravedad.equalsIgnoreCase("alta")) {
            System.out.println("⚠️ ALERTA: Requiere atención inmediata");
        }
        System.out.println("=========================================\n");
    }
    
    public void solicitarMaterial(String material, int cantidad, String urgencia) {
        System.out.println("\n===== SOLICITUD DE MATERIAL =====");
        System.out.println("Solicitante: " + getNombreCompleto());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Material: " + material);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Urgencia: " + urgencia);
        System.out.println("Estado: ENVIADO A ALMACÉN");
        System.out.println("=================================\n");
    }
    
    public void generarReporteLaboral() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      REPORTE LABORAL - EMPLEADO OPERATIVO  ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Empleado: " + getNombreCompleto());
        System.out.println("ID: " + getId());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Nivel: " + nivelAutoridad);
        System.out.println("Turno: " + turno);
        System.out.println("Tipo contrato: " + (tiempoCompleto ? "Tiempo Completo" : "Medio Tiempo"));
        System.out.println("Horas extras acumuladas: " + horasExtras + " hrs");
        System.out.println("Salario base: $" + String.format("%.2f", getSalarioBase()));
        System.out.println("Salario total (con extras): $" + String.format("%.2f", calcularSalarioTotal()));
        System.out.println("Antigüedad: " + calcularAniosServicio() + " años");
        System.out.println("Estado: " + (isActivo() ? "ACTIVO" : "INACTIVO"));
        System.out.println("══════════════════════════════════════════════\n");
    }
}