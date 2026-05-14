package cl.duoc.notificaciones_service.controller;

import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.service.NotificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService service;

    @GetMapping
    public List<Notificacion> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Notificacion getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Notificacion create(@RequestBody Notificacion notificacion) {
        return service.create(notificacion);
    }

    @PutMapping("/{id}")
    public Notificacion update(@PathVariable Long id,
                               @RequestBody Notificacion notificacion) {
        return service.update(id, notificacion);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}