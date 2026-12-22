package com.nachowicdev.calendario.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 255)
    private String correo;

    @Getter(AccessLevel.NONE)
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "fecha_creacion", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime fechaCreacion;

    @Column(nullable = false)
    private boolean activo;

    protected Usuario() {}

    public Usuario(String nombre, String correo, String passwordHash) {
        this.cambiarNombre(nombre);
        this.cambiarCorreo(correo);
        this.cambiarPasswordHash(passwordHash);
        this.activarCuenta();
    }

    public void cambiarNombre(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        String nombreLimpio = nuevoNombre.trim();

        if (nombreLimpio.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede superar los 100 caracteres.");
        }

        this.nombre = nombreLimpio;
    }

    public void cambiarCorreo(String nuevoCorreo) {
        if (nuevoCorreo == null || nuevoCorreo.isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }

        String correoLimpio = nuevoCorreo.trim();

        if (correoLimpio.length() > 255) {
            throw new IllegalArgumentException("El correo no puede superar los 255 caracteres.");
        }

        this.correo = correoLimpio;
    }

    public void cambiarPasswordHash(String nuevaPasswordHash) {
        if (nuevaPasswordHash == null || nuevaPasswordHash.isBlank()) {
            throw new IllegalArgumentException("El hash de la contraseña no puede estar vacía.");
        }

        String passwordHashLimpia = nuevaPasswordHash.trim();

        if (passwordHashLimpia.length() > 255) {
            throw new IllegalArgumentException("El hash de la contraseña no puede superar los 255 caracteres.");
        }

        this.passwordHash = passwordHashLimpia;
    }

    public void activarCuenta() {
        this.activo = true;
    }

    public void desactivarCuenta() {
        this.activo = false;
    }
}
