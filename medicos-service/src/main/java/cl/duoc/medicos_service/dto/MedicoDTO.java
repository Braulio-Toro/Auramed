package cl.duoc.medicos_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MedicoDTO {
    private Long id;
    private String nombre;
    private String especialidad;
    private String telefono;
    private String email;
}
