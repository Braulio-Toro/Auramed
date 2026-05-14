package cl.duoc.historial_clinico_service.controller;

import cl.duoc.historial_clinico_service.dto.HistorialClinicoDTO;
import cl.duoc.historial_clinico_service.mapper.HistorialClinicoMapper;
import cl.duoc.historial_clinico_service.model.HistorialClinico;
import cl.duoc.historial_clinico_service.service.HistorialClinicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/historial-clinico")
public class HistorialClinicoController {

    @Autowired
    private HistorialClinicoService service;

    @Autowired
    private HistorialClinicoMapper mapper;

    @GetMapping
    public List<HistorialClinicoDTO> listarTodos() {
        return service.obtenerTodos().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialClinicoDTO> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(mapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint adicional para buscar por paciente
    @GetMapping("/paciente/{pacienteId}")
    public List<HistorialClinicoDTO> obtenerPorPaciente(@PathVariable Long pacienteId) {
        return service.obtenerPorPaciente(pacienteId).stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public HistorialClinicoDTO crearHistorial(@RequestBody HistorialClinicoDTO dto) {
        HistorialClinico historial = mapper.toEntity(dto);
        HistorialClinico guardado = service.guardarHistorial(historial);
        return mapper.toDTO(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialClinicoDTO> actualizarHistorial(@PathVariable Long id, @RequestBody HistorialClinicoDTO dto) {
        return service.obtenerPorId(id)
                .map(existente -> {
                    existente.setPacienteId(dto.getPacienteId());
                    existente.setMedicoId(dto.getMedicoId());
                    existente.setDiagnostico(dto.getDiagnostico());
                    existente.setFecha(dto.getFecha());

                    HistorialClinico actualizado = service.guardarHistorial(existente);
                    return ResponseEntity.ok(mapper.toDTO(actualizado));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHistorial(@PathVariable Long id) {
        if (service.obtenerPorId(id).isPresent()) {
            service.eliminarHistorial(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}