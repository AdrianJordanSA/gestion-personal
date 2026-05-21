package com.rrhh.gestion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoResponseDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private Double salario;
    private LocalDate fechaIngreso;
    private Long departamentoId;
    private String departamentoNombre;
}
