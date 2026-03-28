package com.proje.projectcrud.controller;

import com.proje.projectcrud.dto.EmpleadoDTO;
import com.proje.projectcrud.dto.ResultadoEmpleadoDTO;
import com.proje.projectcrud.entity.Empleado;
import com.proje.projectcrud.service.EmpleadoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    // ================== LISTAR ==================
    @GetMapping
    public List<EmpleadoDTO> empleados() {
        return service.empleados();
    }

    // ================== INSERTAR ==================
    @PostMapping
    public ResultadoEmpleadoDTO insertar(@RequestBody Empleado empleado) {
        return service.insertar(empleado);
    }

    // ================== ACTUALIZAR ==================
    @PutMapping("/{id}")
    public ResultadoEmpleadoDTO actualizar(
            @PathVariable Long id,
            @RequestBody Empleado empleado) {

        empleado.setIdEmpleado(id);
        return service.actualizar(empleado);
    }

    // ================== ELIMINAR ==================
    @DeleteMapping("/{id}")
    public ResultadoEmpleadoDTO eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}