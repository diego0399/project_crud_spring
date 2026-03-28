package com.proje.projectcrud.dto;

public class ResultadoEmpleadoDTO {
    private int resultado;
    private String mensaje;

    public ResultadoEmpleadoDTO(int resultado, String mensaje) {
        this.resultado = resultado;
        this.mensaje = mensaje;
    }

    public int getResultado() {
        return resultado;
    }

    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
