package com.proje.projectcrud.dto;

public class UsuarioDTO {
    private Long idUsuario;
    private String login;

    // Constructor vacío requerido por Jackson
    public UsuarioDTO() {}

    // Constructor para proyección directa en JPQL
    public UsuarioDTO(Long idUsuario, String login) {
        this.idUsuario = idUsuario;
        this.login = login;
    }
    public UsuarioDTO(String login) {
        this.login = login;
    }

    // Getters y setters
    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }
}
