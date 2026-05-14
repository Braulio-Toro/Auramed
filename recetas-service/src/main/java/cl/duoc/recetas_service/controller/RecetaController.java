package cl.duoc.recetas_service.controller;
import cl.duoc.recetas_service.model.Receta;
import cl.duoc.recetas_service.service.RecetaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
@RequiredArgsConstructor
public class RecetaController {

    private final RecetaService service;

    @GetMapping
    public List<Receta> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Receta getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Receta create(@RequestBody Receta receta) {
        return service.create(receta);
    }

    @PutMapping("/{id}")
    public Receta update(@PathVariable Long id, @RequestBody Receta receta) {
        return service.update(id, receta);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}