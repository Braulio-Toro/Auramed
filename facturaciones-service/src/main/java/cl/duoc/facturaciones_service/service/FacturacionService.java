package cl.duoc.facturaciones_service.service;

import cl.duoc.facturaciones_service.clients.PacienteFeign;
import cl.duoc.facturaciones_service.dto.PacienteDTO;
import cl.duoc.facturaciones_service.model.Facturacion;
import cl.duoc.facturaciones_service.repository.FacturacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturacionService {

    private final FacturacionRepository repository;
    private final PacienteFeign pacienteFeign;

    public List<Facturacion> getAll() {
        return repository.findAll();
    }

    public Facturacion getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facturación no encontrada"));
    }

    public Facturacion create(Facturacion facturacion) {

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(facturacion.getPacienteId());

        return repository.save(facturacion);
    }

    public Facturacion update(Long id, Facturacion facturacion) {

        Facturacion existing = getById(id);

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(facturacion.getPacienteId());

        existing.setPacienteId(facturacion.getPacienteId());
        existing.setMonto(facturacion.getMonto());
        existing.setEstadoPago(facturacion.getEstadoPago());
        existing.setFecha(facturacion.getFecha());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}