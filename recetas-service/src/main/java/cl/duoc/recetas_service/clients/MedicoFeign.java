package cl.duoc.recetas_service.clients;

import cl.duoc.recetas_service.dto.MedicoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "medicos-service",
        url = "http://localhost:8092/api/v1/medicos"
)
public interface MedicoFeign {

    @GetMapping("/{id}")
    MedicoDTO buscarPorId(@PathVariable Long id);

    @GetMapping
    List<MedicoDTO> listarMedicos();
}