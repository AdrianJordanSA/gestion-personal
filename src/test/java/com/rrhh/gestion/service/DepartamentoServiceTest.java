package com.rrhh.gestion.service;

import com.rrhh.gestion.exception.ResourceNotFoundException;
import com.rrhh.gestion.model.Departamento;
import com.rrhh.gestion.repository.DepartamentoRepository;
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
class DepartamentoServiceTest {

    @Mock
    private DepartamentoRepository departamentoRepository;

    @InjectMocks
    private DepartamentoService departamentoService;

    @Test
    void testGuardarExitoso() {
        Departamento departamento = new Departamento();
        departamento.setNombre("Recursos Humanos");
        departamento.setUbicacion("Edificio A");

        Departamento savedDepartamento = new Departamento();
        savedDepartamento.setId(1L);
        savedDepartamento.setNombre("Recursos Humanos");
        savedDepartamento.setUbicacion("Edificio A");

        when(departamentoRepository.save(any(Departamento.class))).thenReturn(savedDepartamento);

        Departamento result = Objects.requireNonNull(departamentoService.guardar(departamento));

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Recursos Humanos", result.getNombre());
        assertEquals("Edificio A", result.getUbicacion());
        verify(departamentoRepository, times(1)).save(any(Departamento.class));
    }

    @Test
    void testBuscarPorIdExistente() {
        Departamento departamento = new Departamento();
        departamento.setId(1L);
        departamento.setNombre("Recursos Humanos");
        departamento.setUbicacion("Edificio A");

        when(departamentoRepository.findById(1L)).thenReturn(Optional.of(departamento));

        Departamento result = Objects.requireNonNull(departamentoService.buscarPorId(1L));

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Recursos Humanos", result.getNombre());
        verify(departamentoRepository, times(1)).findById(1L);
    }

    @Test
    void testBuscarPorIdNoExistente() {
        when(departamentoRepository.findById(999L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> departamentoService.buscarPorId(999L)
        );

        assertEquals("Departamento no encontrado con ID: 999", exception.getMessage());
        verify(departamentoRepository, times(1)).findById(999L);
    }
}
