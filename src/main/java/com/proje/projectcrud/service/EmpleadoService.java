package com.proje.projectcrud.service;

import com.proje.projectcrud.dto.EmpleadoDTO;
import com.proje.projectcrud.dto.ResultadoEmpleadoDTO;
import com.proje.projectcrud.dto.TipoEmpleadoDTO;
import com.proje.projectcrud.dto.UsuarioDTO;
import com.proje.projectcrud.entity.Empleado;
import com.proje.projectcrud.entity.TipoEmpleado;
import com.proje.projectcrud.repo.EmpleadoRepository;
import com.proje.projectcrud.repo.TipoEmpleadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio encargado de la lógica de negocio relacionada
 * con la gestión de empleados.
 *
 * Contiene operaciones de:
 * - Listado
 * - Inserción
 * - Actualización
 * - Eliminación
 *
 * Maneja validaciones básicas y control de duplicados.
 */
@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepo;
    private final TipoEmpleadoRepository tipoRepo;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param empleadoRepo Repositorio de empleados
     * @param tipoRepo     Repositorio de tipos de empleado
     */
    public EmpleadoService(EmpleadoRepository empleadoRepo,
                           TipoEmpleadoRepository tipoRepo) {
        this.empleadoRepo = empleadoRepo;
        this.tipoRepo = tipoRepo;
    }

    // =====================================================
    // LISTAR EMPLEADOS
    // =====================================================

    /**
     * Obtiene la lista completa de empleados en formato DTO.
     *
     * @return Lista de empleados proyectados como EmpleadoDTO
     */
    @Transactional(readOnly = true)
    public List<EmpleadoDTO> empleados() {
        return empleadoRepo.findAllWithRelations().stream()
                .map(e -> new EmpleadoDTO(
                        e.getIdEmpleado(),
                        e.getNombre(),
                        e.getApellido(),
                        e.getCorreo(),
                        e.getCarnet(),
                        e.getFechaNacimiento(),
                        e.getUsuario() != null
                                ? new UsuarioDTO(
                                e.getUsuario().getIdUsuario(),  // ahora sí se devuelve
                                e.getUsuario().getLogin()
                        )
                                : null,
                        e.getTipoEmpleado() != null
                                ? new TipoEmpleadoDTO(
                                e.getTipoEmpleado().getIdTipoEmpleado(),
                                e.getTipoEmpleado().getNombre()
                        )
                                : null
                ))
                .toList();
    }

    // =====================================================
    // INSERTAR EMPLEADO
    // =====================================================

    /**
     * Inserta un nuevo empleado validando:
     * - Datos obligatorios
     * - Duplicidad de correo
     * - Duplicidad de carnet
     * - Existencia del tipo de empleado
     *
     * @param e Entidad empleado a registrar
     * @return ResultadoEmpleadoDTO con código y mensaje del resultado
     */
    @Transactional
    public ResultadoEmpleadoDTO insertar(Empleado e) {

        // Validación de campos obligatorios
        if (datosInvalidos(e, false)) {
            return new ResultadoEmpleadoDTO(0, "Datos incompletos");
        }

        // Validación de correo duplicado
        if (empleadoRepo.countCorreoDuplicado(e.getCorreo(), null) > 0) {
            return new ResultadoEmpleadoDTO(-2, "Correo duplicado");
        }

        // Validación de carnet duplicado
        if (empleadoRepo.countCarnetDuplicado(e.getCarnet(), null) > 0) {
            return new ResultadoEmpleadoDTO(-1, "Carnet duplicado");
        }

        // Verificar existencia del tipo de empleado
        Optional<TipoEmpleado> tipoOpt =
                tipoRepo.findById(e.getTipoEmpleado().getIdTipoEmpleado());

        if (tipoOpt.isEmpty()) {
            return new ResultadoEmpleadoDTO(0, "Tipo de empleado no existe");
        }

        // Asignar tipo gestionado por JPA
        e.setTipoEmpleado(tipoOpt.get());

        // Guardar empleado
        empleadoRepo.save(e);

        return new ResultadoEmpleadoDTO(1, "Empleado insertado correctamente");
    }

    // =====================================================
    // ACTUALIZAR EMPLEADO
    // =====================================================

    /**
     * Actualiza un empleado existente validando:
     * - Existencia del empleado
     * - Campos obligatorios
     * - Duplicidad de correo
     * - Duplicidad de carnet
     * - Existencia del tipo de empleado
     *
     * @param e Entidad empleado con datos actualizados
     * @return ResultadoEmpleadoDTO con estado de la operación
     */
    @Transactional
    public ResultadoEmpleadoDTO actualizar(Empleado e) {

        // Validación básica
        if (datosInvalidos(e, true)) {
            return new ResultadoEmpleadoDTO(0, "Datos incompletos");
        }

        // Verificar existencia
        Optional<Empleado> existenteOpt =
                empleadoRepo.findById(e.getIdEmpleado());

        if (existenteOpt.isEmpty()) {
            return new ResultadoEmpleadoDTO(0, "Empleado no existe");
        }

        // Validar duplicados
        if (empleadoRepo.countCorreoDuplicado(e.getCorreo(), e.getIdEmpleado()) > 0) {
            return new ResultadoEmpleadoDTO(-2, "Ese correo ya existe");
        }

        if (empleadoRepo.countCarnetDuplicado(e.getCarnet(), e.getIdEmpleado()) > 0) {
            return new ResultadoEmpleadoDTO(-1, "Ese carnet ya existe");
        }

        // Verificar tipo empleado
        Optional<TipoEmpleado> tipoOpt =
                tipoRepo.findById(e.getTipoEmpleado().getIdTipoEmpleado());

        if (tipoOpt.isEmpty()) {
            return new ResultadoEmpleadoDTO(0, "Tipo de empleado no existe");
        }

        // Obtener entidad gestionada
        Empleado existente = existenteOpt.get();

        // Actualizar campos
        existente.setNombre(e.getNombre());
        existente.setApellido(e.getApellido());
        existente.setCorreo(e.getCorreo());
        existente.setCarnet(e.getCarnet());
        existente.setFechaNacimiento(e.getFechaNacimiento());
        existente.setTipoEmpleado(tipoOpt.get());

        return new ResultadoEmpleadoDTO(1, "Empleado actualizado correctamente");
    }

    // =====================================================
    // ELIMINAR EMPLEADO
    // =====================================================

    /**
     * Elimina un empleado por su ID.
     * Si existe relación con Usuario, se rompe la relación
     * para evitar inconsistencias en la eliminación.
     *
     * @param idEmpleado ID del empleado a eliminar
     * @return ResultadoEmpleadoDTO indicando el resultado
     */
    @Transactional
    public ResultadoEmpleadoDTO eliminar(Long idEmpleado) {

        if (idEmpleado == null) {
            return new ResultadoEmpleadoDTO(0, "ID inválido");
        }

        Optional<Empleado> opt =
                empleadoRepo.findByIdWithUsuario(idEmpleado);

        if (opt.isEmpty()) {
            return new ResultadoEmpleadoDTO(0, "Empleado no existe");
        }

        Empleado e = opt.get();

        // Romper relación bidireccional si existe
        if (e.getUsuario() != null) {
            e.getUsuario().setEmpleado(null);
            e.setUsuario(null);
        }

        empleadoRepo.delete(e);

        return new ResultadoEmpleadoDTO(1, "Empleado eliminado correctamente");
    }

    // =====================================================
    // MÉTODOS PRIVADOS DE VALIDACIÓN
    // =====================================================

    /**
     * Valida si los datos del empleado son inválidos.
     *
     * @param e          Empleado a validar
     * @param validarId  Indica si se debe validar que el ID no sea null
     * @return true si los datos son inválidos
     */
    private boolean datosInvalidos(Empleado e, boolean validarId) {

        if (e == null) return true;

        if (validarId && e.getIdEmpleado() == null) return true;

        return vacio(e.getNombre())
                || vacio(e.getApellido())
                || vacio(e.getCorreo())
                || vacio(e.getCarnet())
                || e.getFechaNacimiento() == null
                || e.getTipoEmpleado() == null
                || e.getTipoEmpleado().getIdTipoEmpleado() == null;
    }

    /**
     * Verifica si un String es nulo o está en blanco.
     *
     * @param s Cadena a validar
     * @return true si es null o solo contiene espacios
     */
    private boolean vacio(String s) {
        return s == null || s.isBlank();
    }
}
