package Dependencias;

import java.time.LocalDate;

public abstract class Empleado extends ActorEmpresa {
    
    // Atributos específicos de Empleado - ENCAPSULAMIENTO
    private String cargo;
    private double salarioBase;
    private String departamento;
    private LocalDate fechaContratacion;
    private boolean activo;
    
    // Constructor
    public Empleado(String id, String nombre, String apellido, String telefono,
                    String email, String direccion, String cargo, 
                    double salarioBase, String departamento) {
        // Llama al constructor de la clase padre (ActorEmpresa)
        super(id, nombre, apellido, telefono, email, direccion);
        
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
        this.fechaContratacion = LocalDate.now();
        this.activo = true;
    }
    
    // Getters y Setters
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public double getSalarioBase() {
        return salarioBase;
    }
    
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    // Implementación del método abstracto de ActorEmpresa
    @Override
    public String obtenerTipo() {
        return "Empleado";
    }
    
    // Método abstracto que cada tipo de empleado implementará diferente
    // POLIMORFISMO - cada empleado calcula su salario diferente
    public abstract double calcularSalarioTotal();
    
    // Método abstracto para obtener beneficios según el tipo de empleado
    public abstract String obtenerBeneficios();
    
    // Implementación del método abstracto obtenerInformacion
    @Override
    public String obtenerInformacion() {
        return "Cargo: " + cargo + "\n" +
               "Departamento: " + departamento + "\n" +
               "Salario Base: $" + salarioBase + "\n" +
               "Salario Total: $" + calcularSalarioTotal() + "\n" +
               "Fecha Contratación: " + fechaContratacion + "\n" +
               "Estado: " + (activo ? "Activo" : "Inactivo") + "\n" +
               "Beneficios: " + obtenerBeneficios();
    }
    
    // Método para dar de baja a un empleado
    public void darDeBaja() {
        this.activo = false;
        System.out.println("El empleado " + getNombreCompleto() + " ha sido dado de baja.");
    }
    
    // Método para reactivar a un empleado
    public void reactivar() {
        this.activo = true;
        System.out.println("El empleado " + getNombreCompleto() + " ha sido reactivado.");
    }
    
    // Método para calcular años de servicio
    public int calcularAniosServicio() {
        return LocalDate.now().getYear() - fechaContratacion.getYear();
    }
}