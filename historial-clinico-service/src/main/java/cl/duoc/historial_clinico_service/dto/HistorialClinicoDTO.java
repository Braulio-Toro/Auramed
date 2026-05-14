package cl.duoc.historial_clinico_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HistorialClinicoDTO {
    private Long id;
    private Long pacienteId;
    private Long medicoId;
    private String diagnostico;
    private LocalDate fecha;
}