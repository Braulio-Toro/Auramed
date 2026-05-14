package cl.duoc.notificaciones_service.service;

import cl.duoc.notificaciones_service.clients.PacienteFeign;
import cl.duoc.notificaciones_service.dto.PacienteDTO;
import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository repository;
    private final PacienteFeign pacienteFeign;

    public List<Notificacion> getAll() {
        return repository.findAll();
    }

    public Notificacion getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificación no encontrada"));
    }

    public Notificacion create(Notificacion notificacion) {

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(notificacion.getPacienteId());

        return repository.save(notificacion);
    }

    public Notificacion update(Long id, Notificacion notificacion) {

        Notificacion existing = getById(id);

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(notificacion.getPacienteId());

        existing.setPacienteId(notificacion.getPacienteId());
        existing.setMensaje(notificacion.getMensaje());
        existing.setTipo(notificacion.getTipo());
        existing.setFechaEnvio(notificacion.getFechaEnvio());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}