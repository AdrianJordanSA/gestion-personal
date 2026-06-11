package com.rrhh.gestion.service;

import com.rrhh.gestion.exception.ResourceNotFoundException;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.model.Empleado;
import com.rrhh.gestion.repository.DepartamentoRepository;
import com.rrhh.gestion.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;

    public Empleado guardar(Empleado empleado) {
        // Verify if email is already registered by another employee
        if (empleado.getEmail() != null) {
            empleadoRepository.findByEmail(empleado.getEmail())
                    .ifPresent(existingEmpleado -> {
                        if (!existingEmpleado.getId().equals(empleado.getId())) {
                            throw new ResourceNotFoundException("Email ya registrado: " + empleado.getEmail());
                        }
                    });
        }

        // Verify if department exists
        if (empleado.getDepartamento() != null && empleado.getDepartamento().getId() != null) {
            Departamento departamento = Objects.requireNonNull(departamentoRepository.findById(empleado.getDepartamento().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Departamento no encontrado con ID: " + empleado.getDepartamento().getId())));
            empleado.setDepartamento(departamento);
        }

        return empleadoRepository.save(empleado);
    }

    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public Empleado buscarPorId(Long id) {
        return Objects.requireNonNull(empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + id)));
    }

    public void eliminar(Long id) {
        Empleado empleado = Objects.requireNonNull(buscarPorId(id));
        empleadoRepository.delete(empleado);
    }
}
