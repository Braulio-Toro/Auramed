package cl.duoc.examenes_service.service;

import cl.duoc.examenes_service.clients.PacienteFeign;
import cl.duoc.examenes_service.dto.PacienteDTO;
import cl.duoc.examenes_service.model.Examen;
import cl.duoc.examenes_service.repository.ExamenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamenService {

    private final ExamenRepository repository;
    private final PacienteFeign pacienteFeign;

    public List<Examen> getAll() {
        return repository.findAll();
    }

    public Examen getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Examen no encontrado"));
    }

    public Examen create(Examen examen) {

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(examen.getPacienteId());

        return repository.save(examen);
    }

    public Examen update(Long id, Examen examen) {

        Examen existing = getById(id);

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(examen.getPacienteId());

        existing.setPacienteId(examen.getPacienteId());
        existing.setTipoExamen(examen.getTipoExamen());
        existing.setResultado(examen.getResultado());
        existing.setEstado(examen.getEstado());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}