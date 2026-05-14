package cl.duoc.examenes_service.controller;

import cl.duoc.examenes_service.model.Examen;
import cl.duoc.examenes_service.service.ExamenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examenes")
@RequiredArgsConstructor
public class ExamenController {

    private final ExamenService service;

    @GetMapping
    public List<Examen> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Examen getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Examen create(@RequestBody Examen examen) {
        return service.create(examen);
    }

    @PutMapping("/{id}")
    public Examen update(@PathVariable Long id, @RequestBody Examen examen) {
        return service.update(id, examen);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}