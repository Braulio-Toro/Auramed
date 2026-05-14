package cl.duoc.pacientes_service.controller;

import cl.duoc.pacientes_service.dto.PacienteDTO;
import cl.duoc.pacientes_service.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService service;

    @GetMapping
    public List<PacienteDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PacienteDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public PacienteDTO create(@RequestBody PacienteDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PacienteDTO update(@PathVariable Long id, @RequestBody PacienteDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}