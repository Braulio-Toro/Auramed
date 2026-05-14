package cl.duoc.facturaciones_service.controller;

import cl.duoc.facturaciones_service.model.Facturacion;
import cl.duoc.facturaciones_service.service.FacturacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturaciones")
@RequiredArgsConstructor
public class FacturacionController {

    private final FacturacionService service;

    @GetMapping
    public List<Facturacion> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Facturacion getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Facturacion create(@RequestBody Facturacion facturacion) {
        return service.create(facturacion);
    }

    @PutMapping("/{id}")
    public Facturacion update(@PathVariable Long id, @RequestBody Facturacion facturacion) {
        return service.update(id, facturacion);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}