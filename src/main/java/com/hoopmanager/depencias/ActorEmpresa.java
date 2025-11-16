package com.hoopmanager.depencias;

import java.time.LocalDate;

/**
 * Clase abstracta que representa un actor dentro de la empresa.
 * Contiene validación/normalización simple para el campo telefono.
 */
public abstract class ActorEmpresa {
    private String nombre;
    private String apellido;
    private String telefono; // almacenado normalizado (ej. +34123456789 o 612345678)
    private String email;
    private String direccion;
    private LocalDate fechaRegistro;

    public ActorEmpresa() {
        this.fechaRegistro = LocalDate.now();
    }

    public ActorEmpresa(String nombre, String apellido, String telefono, String email, String direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        setTelefono(telefono);
        this.email = email;
        this.direccion = direccion;
        this.fechaRegistro = LocalDate.now();
    }

    // Getters y setters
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

    /**
     * Normaliza y valida el teléfono antes de almacenarlo.
     * Normalización básica:
     * - Elimina espacios, guiones y paréntesis
     * - Permite un '+' al inicio
     * - Si contiene otros caracteres no permitidos, lanza IllegalArgumentException
     */
    public void setTelefono(String telefono) {
        if (telefono == null) {
            this.telefono = null;
            return;
        }
        String t = telefono.trim();
        // quitar espacios, guiones y paréntesis
        t = t.replaceAll("[\\s\-()]+", "");

        // permitir + al inicio
        if (t.startsWith("+")) {
            String rest = t.substring(1);
            if (!rest.matches("\\d+")) {
                throw new IllegalArgumentException("Teléfono inválido: contiene caracteres no numéricos");
            }
            this.telefono = "+" + rest;
            return;
        }

        // sin +, debe ser solo dígitos
        if (!t.matches("\\d+")) {
            throw new IllegalArgumentException("Teléfono inválido: contiene caracteres no numéricos");
        }

        this.telefono = t;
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

    @Override
    public String toString() {
        return "ActorEmpresa{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                ", direccion='" + direccion + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}
