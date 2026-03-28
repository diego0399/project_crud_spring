package com.proje.projectcrud.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsuarioValidacionDTO {

    private Integer resultado;
    private Long idUsuario;
    private String login;
    private String nombre;
    private String apellido;
    private String correo;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date fechaNacimiento;
    private String carnet;
    private Integer idTipoEmpleado;
    private String mensaje;

    public UsuarioValidacionDTO(Integer resultado, Long idUsuario, String login,
                                String nombre, String apellido, String correo,
                                Date fechaNacimiento, String carnet,
                                Integer idTipoEmpleado) {
        this.resultado = resultado;
        this.idUsuario = idUsuario;
        this.login = login;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.carnet = carnet;
        this.idTipoEmpleado = idTipoEmpleado;
    }

    public UsuarioValidacionDTO(Integer resultado, String mensaje) {
        this.resultado = resultado;
        this.mensaje = mensaje;
    }

    // Getters
    public Integer getResultado() { return resultado; }
    public Long getIdUsuario() { return idUsuario; }
    public String getLogin() { return login; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCorreo() { return correo; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public String getCarnet() { return carnet; }
    public Integer getIdTipoEmpleado() { return idTipoEmpleado; }
    public String getMensaje() {return mensaje; }

}