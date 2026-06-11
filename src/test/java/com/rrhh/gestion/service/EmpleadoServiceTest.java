package com.rrhh.gestion.service;

import com.rrhh.gestion.exception.ResourceNotFoundException;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.model.Empleado;
import com.rrhh.gestion.repository.DepartamentoRepository;
import com.rrhh.gestion.repository.EmpleadoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private DepartamentoRepository departamentoRepository;

    @InjectMocks
    private EmpleadoService empleadoService;

    @Test
    void testGuardarExitoso() {
        Empleado empleado = new Empleado();
        empleado.setNombre("Juan");
        empleado.setApellido("Perez");
        empleado.setEmail("juan.perez@example.com");
        empleado.setSalario(50000.0);

        Departamento departamento = new Departamento();
        departamento.setId(1L);
        departamento.setNombre("Recursos Humanos");
        empleado.setDepartamento(departamento);

        Empleado savedEmpleado = new Empleado();
        savedEmpleado.setId(1L);
        savedEmpleado.setNombre("Juan");
        savedEmpleado.setApellido("Perez");
        savedEmpleado.setEmail("juan.perez@example.com");
        savedEmpleado.setSalario(50000.0);
        savedEmpleado.setDepartamento(departamento);

        when(empleadoRepository.findByEmail("juan.perez@example.com")).thenReturn(Optional.empty());
        when(departamentoRepository.findById(1L)).thenReturn(Optional.of(departamento));
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(savedEmpleado);

        Empleado result = Objects.requireNonNull(empleadoService.guardar(empleado));

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Juan", result.getNombre());
        assertEquals("Perez", result.getApellido());
        assertEquals("juan.perez@example.com", result.getEmail());
        verify(empleadoRepository, times(1)).findByEmail("juan.perez@example.com");
        verify(departamentoRepository, times(1)).findById(1L);
        verify(empleadoRepository, times(1)).save(any(Empleado.class));
    }

    @Test
    void testGuardarEmailYaExiste() {
        Empleado nuevoEmpleado = new Empleado();
        nuevoEmpleado.setNombre("Maria");
        nuevoEmpleado.setApellido("Gomez");
        nuevoEmpleado.setEmail("juan.perez@example.com");
        nuevoEmpleado.setSalario(45000.0);

        Empleado empleadoExistente = new Empleado();
        empleadoExistente.setId(2L);
        empleadoExistente.setEmail("juan.perez@example.com");

        when(empleadoRepository.findByEmail("juan.perez@example.com")).thenReturn(Optional.of(empleadoExistente));

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> empleadoService.guardar(nuevoEmpleado)
        );

        assertEquals("Email ya registrado: juan.perez@example.com", exception.getMessage());
        verify(empleadoRepository, times(1)).findByEmail("juan.perez@example.com");
        verify(empleadoRepository, never()).save(Objects.requireNonNull(any(Empleado.class)));
    }

    @Test
    void testGuardarDepartamentoNoExiste() {
        Empleado empleado = new Empleado();
        empleado.setNombre("Carlos");
        empleado.setApellido("Lopez");
        empleado.setEmail("carlos.lopez@example.com");
        empleado.setSalario(55000.0);

        Departamento departamento = new Departamento();
        departamento.setId(999L);
        empleado.setDepartamento(departamento);

        when(empleadoRepository.findByEmail("carlos.lopez@example.com")).thenReturn(Optional.empty());
        when(departamentoRepository.findById(999L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> empleadoService.guardar(empleado)
        );

        assertEquals("Departamento no encontrado con ID: 999", exception.getMessage());
        verify(empleadoRepository, times(1)).findByEmail("carlos.lopez@example.com");
        verify(departamentoRepository, times(1)).findById(999L);
        verify(empleadoRepository, never()).save(Objects.requireNonNull(any(Empleado.class)));
    }
}
