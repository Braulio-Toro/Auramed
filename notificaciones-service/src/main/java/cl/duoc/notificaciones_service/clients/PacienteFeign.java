package cl.duoc.notificaciones_service.clients;

import cl.duoc.notificaciones_service.dto.PacienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "pacientes-service",
        url = "http://localhost:8091/api/v1/pacientes"
)
public interface PacienteFeign {

    @GetMapping("/{id}")
    PacienteDTO buscarPorId(@PathVariable Long id);

    @GetMapping
    List<PacienteDTO> listarPacientes();
}