package cl.duoc.recetas_service.mapper;

import cl.duoc.recetas_service.dto.RecetaDTO;
import cl.duoc.recetas_service.model.Receta;

public class RecetaMapper {

    public static RecetaDTO toDTO(Receta receta) {

        RecetaDTO dto = new RecetaDTO();

        dto.setId(receta.getId());
        dto.setPacienteId(receta.getPacienteId());
        dto.setMedicoId(receta.getMedicoId());
        dto.setMedicamentos(receta.getMedicamentos());
        dto.setFecha(receta.getFecha());

        return dto;
    }

    public static Receta toEntity(RecetaDTO dto) {

        Receta receta = new Receta();

        receta.setId(dto.getId());
        receta.setPacienteId(dto.getPacienteId());
        receta.setMedicoId(dto.getMedicoId());
        receta.setMedicamentos(dto.getMedicamentos());
        receta.setFecha(dto.getFecha());

        return receta;
    }
}