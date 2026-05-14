package cl.duoc.citas_service.service;

import cl.duoc.citas_service.clients.MedicoFeign;
import cl.duoc.citas_service.clients.PacienteFeign;
import cl.duoc.citas_service.dto.MedicoDTO;
import cl.duoc.citas_service.dto.PacienteDTO;
import cl.duoc.citas_service.model.Cita;
import cl.duoc.citas_service.repository.CitaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository repository;
    private final PacienteFeign pacienteFeign;
    private final MedicoFeign medicoFeign;

    public List<Cita> getAll() {
        return repository.findAll();
    }

    public Cita getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
    }

    public Cita create(Cita cita) {

        PacienteDTO paciente = pacienteFeign.buscarPorId(cita.getPacienteId());
        if (paciente == null) {
            throw new RuntimeException("El paciente no existe");
        }

        MedicoDTO medico = medicoFeign.buscarPorId(cita.getDoctorId());
        if (medico == null) {
            throw new RuntimeException("El medico no existe");
        }

        return repository.save(cita);
    }

    public Cita update(Long id, Cita cita) {

        Cita existing = getById(id);

        PacienteDTO paciente = pacienteFeign.buscarPorId(cita.getPacienteId());
        if (paciente == null) {
            throw new RuntimeException("El paciente no existe");
        }

        MedicoDTO medico = medicoFeign.buscarPorId(cita.getDoctorId());
        if (medico == null) {
            throw new RuntimeException("El medico no existe");
        }

        existing.setPacienteId(cita.getPacienteId());
        existing.setDoctorId(cita.getDoctorId());
        existing.setFechaHora(cita.getFechaHora());
        existing.setEstado(cita.getEstado());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}