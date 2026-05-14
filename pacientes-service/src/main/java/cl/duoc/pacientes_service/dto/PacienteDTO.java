package cl.duoc.pacientes_service.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacienteDTO {

    private Long id;
    private String nombre;
    private String rut;
    private LocalDate fechaNacimiento;
    private String telefono;
}