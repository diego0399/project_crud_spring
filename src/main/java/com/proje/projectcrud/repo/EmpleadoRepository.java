package com.proje.projectcrud.repo;

import com.proje.projectcrud.dto.EmpleadoDTO;
import com.proje.projectcrud.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos para la entidad {@link Empleado}.
 *
 * Proporciona métodos personalizados además de los métodos CRUD
 * estándar de {@link JpaRepository}.
 */
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    /**
     * Obtiene todos los empleados proyectados como {@link EmpleadoDTO}.
     * Realiza LEFT JOIN con Usuario y TipoEmpleado para cargar relaciones.
     *
     * @return Lista de EmpleadoDTO
     */
    @Query("SELECT e FROM Empleado e LEFT JOIN FETCH e.usuario LEFT JOIN FETCH e.tipoEmpleado")
    List<Empleado> findAllWithRelations();

    /**
     * Obtiene un empleado por su ID cargando la relación con Usuario.
     *
     * @param id ID del empleado
     * @return Optional con Empleado si existe
     */
    @Query("SELECT e FROM Empleado e " +
            "LEFT JOIN FETCH e.usuario " +
            "WHERE e.idEmpleado = :id")
    Optional<Empleado> findByIdWithUsuario(@Param("id") Long id);

    /**
     * Cuenta cuántos empleados tienen un correo específico,
     * excluyendo opcionalmente un ID determinado.
     *
     * @param correo Correo a verificar
     * @param id     ID a excluir (puede ser null)
     * @return Cantidad de empleados con ese correo
     */
    @Query("SELECT COUNT(e) FROM Empleado e " +
            "WHERE UPPER(e.correo) = UPPER(:correo) " +
            "AND (:id IS NULL OR e.idEmpleado <> :id)")
    long countCorreoDuplicado(@Param("correo") String correo,
                              @Param("id") Long id);

    /**
     * Cuenta cuántos empleados tienen un carnet específico,
     * excluyendo opcionalmente un ID determinado.
     *
     * @param carnet Carnet a verificar
     * @param id     ID a excluir (puede ser null)
     * @return Cantidad de empleados con ese carnet
     */
    @Query("SELECT COUNT(e) FROM Empleado e " +
            "WHERE e.carnet = :carnet " +
            "AND (:id IS NULL OR e.idEmpleado <> :id)")
    long countCarnetDuplicado(@Param("carnet") String carnet,
                              @Param("id") Long id);
}