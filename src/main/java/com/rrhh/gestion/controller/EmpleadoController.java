package com.rrhh.gestion.controller;

import com.rrhh.gestion.dto.EmpleadoRequestDTO;
import com.rrhh.gestion.dto.EmpleadoResponseDTO;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.model.Empleado;
import com.rrhh.gestion.service.EmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> crear(@Valid @RequestBody EmpleadoRequestDTO empleadoRequestDTO) {
        Empleado empleado = new Empleado();
        empleado.setNombre(empleadoRequestDTO.getNombre());
        empleado.setApellido(empleadoRequestDTO.getApellido());
        empleado.setEmail(empleadoRequestDTO.getEmail());
        empleado.setSalario(empleadoRequestDTO.getSalario());
        empleado.setFechaIngreso(empleadoRequestDTO.getFechaIngreso());

        if (empleadoRequestDTO.getDepartamentoId() != null) {
            Departamento departamento = new Departamento();
            departamento.setId(empleadoRequestDTO.getDepartamentoId());
            empleado.setDepartamento(departamento);
        }

        Empleado savedEmpleado = empleadoService.guardar(empleado);

        EmpleadoResponseDTO responseDTO = new EmpleadoResponseDTO(
                savedEmpleado.getId(),
                savedEmpleado.getNombre(),
                savedEmpleado.getApellido(),
                savedEmpleado.getEmail(),
                savedEmpleado.getSalario(),
                savedEmpleado.getFechaIngreso(),
                savedEmpleado.getDepartamento() != null ? savedEmpleado.getDepartamento().getId() : null,
                savedEmpleado.getDepartamento() != null ? savedEmpleado.getDepartamento().getNombre() : null
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> listarTodos() {
        List<Empleado> empleados = empleadoService.listarTodos();

        List<EmpleadoResponseDTO> empleadosDTO = empleados.stream()
                .map(empleado -> new EmpleadoResponseDTO(
                        empleado.getId(),
                        empleado.getNombre(),
                        empleado.getApellido(),
                        empleado.getEmail(),
                        empleado.getSalario(),
                        empleado.getFechaIngreso(),
                        empleado.getDepartamento() != null ? empleado.getDepartamento().getId() : null,
                        empleado.getDepartamento() != null ? empleado.getDepartamento().getNombre() : null
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(empleadosDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> buscarPorId(@PathVariable Long id) {
        Empleado empleado = empleadoService.buscarPorId(id);

        EmpleadoResponseDTO responseDTO = new EmpleadoResponseDTO(
                empleado.getId(),
                empleado.getNombre(),
                empleado.getApellido(),
                empleado.getEmail(),
                empleado.getSalario(),
                empleado.getFechaIngreso(),
                empleado.getDepartamento() != null ? empleado.getDepartamento().getId() : null,
                empleado.getDepartamento() != null ? empleado.getDepartamento().getNombre() : null
        );

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
