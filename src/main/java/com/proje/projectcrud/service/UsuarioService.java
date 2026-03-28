package com.proje.projectcrud.service;

import com.proje.projectcrud.dto.UsuarioValidacionDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

@Service
public class UsuarioService {

    @PersistenceContext
    private EntityManager entityManager;

    public UsuarioValidacionDTO validarUsuario(String login, String password) {

        try{
            StoredProcedureQuery query =
                    entityManager.createStoredProcedureQuery("SP_VALIDAR_USUARIO");

            // IN
            query.registerStoredProcedureParameter("p_login", String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("p_password", String.class, ParameterMode.IN);

            // OUT (Oracle-safe)
            query.registerStoredProcedureParameter("p_resultado", Integer.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_id_usuario", BigDecimal.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_login_usuario", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_nombre", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_apellido", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_correo", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_fecha_nacimiento", Timestamp.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_carnet", String.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_id_tipoempleado", Integer.class, ParameterMode.OUT);

            query.setParameter("p_login", login);
            query.setParameter("p_password", password);

            query.execute();

            Integer resultado = (Integer) query.getOutputParameterValue("p_resultado");

            if((resultado != null) && (resultado == 2)) {
                BigDecimal idBD = (BigDecimal) query.getOutputParameterValue("p_id_usuario");
                Long idUsuario = idBD != null ? idBD.longValue() : null;

                Timestamp ts = (Timestamp) query.getOutputParameterValue("p_fecha_nacimiento");
                Date fecha = ts != null ? new Date(ts.getTime()) : null;

                return new UsuarioValidacionDTO(
                        (Integer) query.getOutputParameterValue("p_resultado"),
                        idUsuario,
                        (String) query.getOutputParameterValue("p_login_usuario"),
                        (String) query.getOutputParameterValue("p_nombre"),
                        (String) query.getOutputParameterValue("p_apellido"),
                        (String) query.getOutputParameterValue("p_correo"),
                        fecha,
                        (String) query.getOutputParameterValue("p_carnet"),
                        (Integer) query.getOutputParameterValue("p_id_tipoempleado")
                );
            } else if (resultado != null && resultado == 1) {
            return new UsuarioValidacionDTO(1, "Contraseña incorrecta");
            } else {
            return new UsuarioValidacionDTO(0, "Login incorrecto");
        }


        }catch (Exception e){
            return new UsuarioValidacionDTO(-1, "Error interno al validar usuario");
        }
    }
}