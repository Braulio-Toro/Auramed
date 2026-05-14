package cl.duoc.historial_clinico_service.mapper;

import cl.duoc.historial_clinico_service.dto.HistorialClinicoDTO;
import cl.duoc.historial_clinico_service.model.HistorialClinico;
import org.springframework.stereotype.Component;

@Component
public class HistorialClinicoMapper {

    public HistorialClinicoDTO toDTO(HistorialClinico entity) {
        if (entity == null) return null;

        return HistorialClinicoDTO.builder()
                .id(entity.getId())
                .pacienteId(entity.getPacienteId())
                .medicoId(entity.getMedicoId())
                .diagnostico(entity.getDiagnostico())
                .fecha(entity.getFecha())
                .build();
    }

    // Convierte de DTO a Entidad
    public HistorialClinico toEntity(HistorialClinicoDTO dto) {
        if (dto == null) return null;

        HistorialClinico entity = new HistorialClinico();
        entity.setId(dto.getId());
        entity.setPacienteId(dto.getPacienteId());
        entity.setMedicoId(dto.getMedicoId());
        entity.setDiagnostico(dto.getDiagnostico());
        entity.setFecha(dto.getFecha());

        return entity;
    }
}