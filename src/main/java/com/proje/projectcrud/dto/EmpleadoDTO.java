package com.proje.projectcrud.dto;

import java.time.LocalDate;
import java.util.Date;

public class EmpleadoDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String correo;
    private String carnet;
    private LocalDate fechaNacimiento;

    private UsuarioDTO usuario;          // DTO anidado
    private TipoEmpleadoDTO tipoEmpleado; // DTO anidado

    public EmpleadoDTO() {}

    // Constructor JPQL
    public EmpleadoDTO(Long id, String nombre, String apellido, String correo, String carnet,
                       LocalDate fechaNacimiento, UsuarioDTO usuario, TipoEmpleadoDTO tipoEmpleado) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.carnet = carnet;
        this.fechaNacimiento = fechaNacimiento;
        this.usuario = usuario;
        this.tipoEmpleado = tipoEmpleado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public UsuarioDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuario = usuario;
    }

    public TipoEmpleadoDTO getTipoEmpleado() {
        return tipoEmpleado;
    }

    public void setTipoEmpleado(TipoEmpleadoDTO tipoEmpleado) {
        this.tipoEmpleado = tipoEmpleado;
    }
}
