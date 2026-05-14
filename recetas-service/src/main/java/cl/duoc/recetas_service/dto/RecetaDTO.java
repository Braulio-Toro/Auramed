package cl.duoc.recetas_service.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RecetaDTO {

    private Long id;
    private Long pacienteId;
    private Long medicoId;
    private String medicamentos;
    private LocalDate fecha;
}