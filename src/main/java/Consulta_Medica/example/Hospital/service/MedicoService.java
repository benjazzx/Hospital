package Consulta_Medica.example.Hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Consulta_Medica.example.Hospital.dto.MedicoRequest;
import Consulta_Medica.example.Hospital.exception.ResourceNotFoundException;
import Consulta_Medica.example.Hospital.model.Especialidad;
import Consulta_Medica.example.Hospital.model.Medico;
import Consulta_Medica.example.Hospital.repository.EspecialidadRepository;
import Consulta_Medica.example.Hospital.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;
    private final EspecialidadRepository especialidadRepository;

    public MedicoService(MedicoRepository medicoRepository, EspecialidadRepository especialidadRepository) {
        this.medicoRepository = medicoRepository;
        this.especialidadRepository = especialidadRepository;
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public List<Medico> listarPorEspecialidad(Long especialidadId) {
        return medicoRepository.findByEspecialidadId(especialidadId);
    }

    public Medico obtener(Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id " + id));
    }

    public Medico crear(MedicoRequest request) {
        Medico medico = new Medico();
        aplicarDatos(medico, request);
        return medicoRepository.save(medico);
    }

    public Medico actualizar(Long id, MedicoRequest request) {
        Medico medico = obtener(id);
        aplicarDatos(medico, request);
        return medicoRepository.save(medico);
    }

    public void eliminar(Long id) {
        Medico medico = obtener(id);
        medicoRepository.delete(medico);
    }

    private void aplicarDatos(Medico medico, MedicoRequest request) {
        Especialidad especialidad = especialidadRepository.findById(request.getEspecialidadId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Especialidad no encontrada con id " + request.getEspecialidadId()));

        medico.setNombre(request.getNombre());
        medico.setApellido(request.getApellido());
        medico.setNumeroColegiado(request.getNumeroColegiado());
        medico.setTelefono(request.getTelefono());
        medico.setEmail(request.getEmail());
        medico.setEspecialidad(especialidad);
    }
}
