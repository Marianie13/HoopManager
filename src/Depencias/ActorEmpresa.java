
package Dependecias;
import java.time.LocalDate;

public abstract class ActorEmpresa {
    private String id;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDate fechaRegistro;

    public ActorEmpresa(String nombre, String apellido, String telefono, String email, String direccion, LocalDate fechaRegistro) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.fechaRegistro = LocalDate.now();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombreCompleto() {
        return this.nombre + " " + this.apellido;
    }

    public abstract String obtenerInformacion();

    public abstract String obtenerTipoActor();

    public void mostrarDatos(){
        System.out.println("=== Datos del Actor de la Empresa ===");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Apellido: " + this.apellido);
        System.out.println("Teléfono: " + this.telefono);
        System.out.println("Email: " + this.email);
        System.out.println("Dirección: " + this.direccion);
        System.out.println("Fecha de Registro: " + this.fechaRegistro);
        System.out.println("Obteniendo Información: " + this.obtenerInformacion());
        System.out.println("Tipo de Actor: " + this.obtenerTipoActor());
        System.out.println("=====================================");
    }

}