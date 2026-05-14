package cl.duoc.medicos_service.controller;

import cl.duoc.medicos_service.dto.MedicoDTO;
import cl.duoc.medicos_service.mapper.MedicoMapper;
import cl.duoc.medicos_service.model.Medico;
import cl.duoc.medicos_service.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @Autowired
    private MedicoMapper medicoMapper; // Inyectamos el Mapper

    @GetMapping
    public List<MedicoDTO> listarMedicos() {
        // Obtenemos la lista de entidades, las mapeamos a DTO y las devolvemos
        return medicoService.obtenerTodos()
                .stream()
                .map(medicoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoDTO> obtenerMedico(@PathVariable Long id) {
        return medicoService.obtenerPorId(id)
                .map(medicoMapper::toDTO) // Si existe, lo mapeamos a DTO
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MedicoDTO crearMedico(@RequestBody MedicoDTO medicoDTO) {
        // 1. DTO -> Entidad
        Medico medico = medicoMapper.toEntity(medicoDTO);
        // 2. Guardar Entidad
        Medico medicoGuardado = medicoService.guardarMedico(medico);
        // 3. Entidad -> DTO (para la respuesta)
        return medicoMapper.toDTO(medicoGuardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoDTO> actualizarMedico(@PathVariable Long id, @RequestBody MedicoDTO medicoDTO) {
        return medicoService.obtenerPorId(id)
                .map(medicoExistente -> {
                    // Actualizamos los datos de la entidad con los del DTO
                    medicoExistente.setNombre(medicoDTO.getNombre());
                    medicoExistente.setEspecialidad(medicoDTO.getEspecialidad());
                    medicoExistente.setTelefono(medicoDTO.getTelefono());
                    medicoExistente.setEmail(medicoDTO.getEmail());

                    Medico actualizado = medicoService.guardarMedico(medicoExistente);
                    return ResponseEntity.ok(medicoMapper.toDTO(actualizado));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMedico(@PathVariable Long id) {
        if (medicoService.obtenerPorId(id).isPresent()) {
            medicoService.eliminarMedico(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}