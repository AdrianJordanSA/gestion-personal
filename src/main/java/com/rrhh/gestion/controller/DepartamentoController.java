package com.rrhh.gestion.controller;

import com.rrhh.gestion.dto.DepartamentoDTO;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.service.DepartamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @PostMapping
    public ResponseEntity<DepartamentoDTO> crear(@RequestBody DepartamentoDTO departamentoDTO) {
        Departamento departamento = new Departamento();
        departamento.setNombre(departamentoDTO.getNombre());
        departamento.setUbicacion(departamentoDTO.getUbicacion());

        Departamento savedDepartamento = departamentoService.guardar(departamento);

        DepartamentoDTO responseDTO = new DepartamentoDTO(
                savedDepartamento.getId(),
                savedDepartamento.getNombre(),
                savedDepartamento.getUbicacion()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoDTO>> listarTodos() {
        List<Departamento> departamentos = departamentoService.listarTodos();

        List<DepartamentoDTO> departamentosDTO = departamentos.stream()
                .map(departamento -> new DepartamentoDTO(
                        departamento.getId(),
                        departamento.getNombre(),
                        departamento.getUbicacion()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(departamentosDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoDTO> buscarPorId(@PathVariable Long id) {
        Departamento departamento = departamentoService.buscarPorId(id);

        DepartamentoDTO departamentoDTO = new DepartamentoDTO(
                departamento.getId(),
                departamento.getNombre(),
                departamento.getUbicacion()
        );

        return ResponseEntity.ok(departamentoDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        departamentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
