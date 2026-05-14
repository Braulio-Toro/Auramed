package cl.duoc.recetas_service.service;

import cl.duoc.recetas_service.clients.MedicoFeign;
import cl.duoc.recetas_service.clients.PacienteFeign;
import cl.duoc.recetas_service.dto.MedicoDTO;
import cl.duoc.recetas_service.dto.PacienteDTO;
import cl.duoc.recetas_service.model.Receta;
import cl.duoc.recetas_service.repository.RecetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecetaService {

    private final RecetaRepository repository;
    private final PacienteFeign pacienteFeign;
    private final MedicoFeign medicoFeign;

    public List<Receta> getAll() {
        return repository.findAll();
    }

    public Receta getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada"));
    }

    public Receta create(Receta receta) {

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(receta.getPacienteId());

        // Validar medico
        MedicoDTO medico = medicoFeign.buscarPorId(receta.getMedicoId());

        return repository.save(receta);
    }

    public Receta update(Long id, Receta receta) {

        Receta existing = getById(id);

        // Validar paciente
        PacienteDTO paciente = pacienteFeign.buscarPorId(receta.getPacienteId());

        // Validar medico
        MedicoDTO medico = medicoFeign.buscarPorId(receta.getMedicoId());

        existing.setPacienteId(receta.getPacienteId());
        existing.setMedicoId(receta.getMedicoId());
        existing.setMedicamentos(receta.getMedicamentos());
        existing.setFecha(receta.getFecha());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}