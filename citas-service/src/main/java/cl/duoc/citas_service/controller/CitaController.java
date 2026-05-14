package cl.duoc.citas_service.controller;

import cl.duoc.citas_service.model.Cita;
import cl.duoc.citas_service.service.CitaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService service;

    @GetMapping
    public List<Cita> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Cita getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Cita create(@RequestBody Cita cita) {
        return service.create(cita);
    }

    @PutMapping("/{id}")
    public Cita update(@PathVariable Long id, @RequestBody Cita cita) {
        return service.update(id, cita);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}