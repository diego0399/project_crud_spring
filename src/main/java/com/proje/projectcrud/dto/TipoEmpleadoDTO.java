package com.proje.projectcrud.dto;

public class TipoEmpleadoDTO {
    private Long idTipoEmpleado;
    private String nombre;

    public TipoEmpleadoDTO(Long idTipoEmpleado, String nombre) {
        this.idTipoEmpleado = idTipoEmpleado;
        this.nombre = nombre;
    }

    public Long getIdTipoEmpleado() {
        return idTipoEmpleado;
    }

    public void setIdTipoEmpleado(Long idTipoEmpleado) {
        this.idTipoEmpleado = idTipoEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}