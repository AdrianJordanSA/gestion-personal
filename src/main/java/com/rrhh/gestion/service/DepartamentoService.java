package com.rrhh.gestion.service;

import com.rrhh.gestion.exception.ResourceNotFoundException;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.repository.DepartamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public Departamento guardar(Departamento departamento) {
        return Objects.requireNonNull(departamentoRepository.save(departamento));
    }

    public List<Departamento> listarTodos() {
        return departamentoRepository.findAll();
    }

    public Departamento buscarPorId(Long id) {
        return Objects.requireNonNull(departamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departamento no encontrado con ID: " + id)));
    }

    public void eliminar(Long id) {
        Departamento departamento = Objects.requireNonNull(buscarPorId(id));
        departamentoRepository.delete(departamento);
    }
}
