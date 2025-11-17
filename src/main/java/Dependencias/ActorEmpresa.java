package Dependencias;

import java.time.LocalDate;
import java.util.Objects;

public abstract class ActorEmpresa {
    private String id;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDate fechaRegistro;

    protected ActorEmpresa(String id, String nombre, String apellido, String telefono,
                           String email, String direccion) {
        setId(id);
        this.nombre = Objects.requireNonNull(nombre, "nombre no puede ser nulo");
        this.apellido = Objects.requireNonNull(apellido, "apellido no puede ser nulo");
        setTelefono(telefono);
        this.email = Objects.requireNonNull(email, "email no puede ser nulo");
        this.direccion = Objects.requireNonNull(direccion, "direccion no puede ser nula");
        this.fechaRegistro = LocalDate.now();
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = Objects.requireNonNull(nombre, "nombre no puede ser nulo");
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = Objects.requireNonNull(apellido, "apellido no puede ser nulo");
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null) {
            this.telefono = null;
            return;
        }
        String normalizado = telefono.trim().replaceAll("[\\s\\-()]+", "");
        if (normalizado.isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede quedar vacío");
        }
        if (normalizado.startsWith("+")) {
            String resto = normalizado.substring(1);
            if (!resto.matches("\\d+")) {
                throw new IllegalArgumentException("El teléfono solo puede contener dígitos después del '+'");
            }
            this.telefono = "+" + resto;
            return;
        }
        if (!normalizado.matches("\\d+")) {
            throw new IllegalArgumentException("El teléfono debe contener únicamente dígitos");
        }
        this.telefono = normalizado;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email, "email no puede ser nulo");
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = Objects.requireNonNull(direccion, "direccion no puede ser nula");
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = Objects.requireNonNull(fechaRegistro, "fechaRegistro no puede ser nula");
    }

    public String getNombreCompleto() {
        return this.nombre + " " + this.apellido;
    }

    public abstract String obtenerInformacion();

    public abstract String obtenerTipo();

    public void mostrarDatos() {
        System.out.println("=== Datos del Actor de la Empresa ===");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Apellido: " + this.apellido);
        System.out.println("Teléfono: " + this.telefono);
        System.out.println("Email: " + this.email);
        System.out.println("Dirección: " + this.direccion);
        System.out.println("Fecha de Registro: " + this.fechaRegistro);
        System.out.println("Obteniendo Información: " + this.obtenerInformacion());
        System.out.println("Tipo de Actor: " + this.obtenerTipo());
        System.out.println("=====================================");
    }
}