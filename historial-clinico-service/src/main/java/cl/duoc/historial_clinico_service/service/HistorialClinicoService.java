package cl.duoc.historial_clinico_service.service;

import cl.duoc.historial_clinico_service.model.HistorialClinico;
import cl.duoc.historial_clinico_service.repository.HistorialClinicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HistorialClinicoService {

    @Autowired
    private HistorialClinicoRepository repository;

    public List<HistorialClinico> obtenerTodos() {
        return repository.findAll();
    }

    public Optional<HistorialClinico> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public List<HistorialClinico> obtenerPorPaciente(Long pacienteId) {
        return repository.findByPacienteId(pacienteId);
    }

    public HistorialClinico guardarHistorial(HistorialClinico historial) {
        return repository.save(historial);
    }

    public void eliminarHistorial(Long id) {
        repository.deleteById(id);
    }
}