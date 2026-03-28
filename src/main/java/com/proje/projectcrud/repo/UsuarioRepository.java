package com.proje.projectcrud.repo;

import com.proje.projectcrud.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Procedure(name = "Usuario.validarUsuario")
    void validarUsuario(
            @Param("p_login") String login,
            @Param("p_password") String password,
            @Param("p_resultado") Integer[] resultado,
            @Param("p_id_usuario") Long[] idUsuario,
            @Param("p_login_usuario") String[] loginUsuario,
            @Param("p_nombre") String[] nombre,
            @Param("p_apellido") String[] apellido,
            @Param("p_correo") String[] correo,
            @Param("p_fecha_nacimiento") java.util.Date[] fechaNacimiento,
            @Param("p_carnet") String[] carnet,
            @Param("p_id_tipoempleado") Integer[] idTipoEmpleado
    );
}