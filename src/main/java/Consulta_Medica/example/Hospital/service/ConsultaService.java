package Consulta_Medica.example.Hospital.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import Consulta_Medica.example.Hospital.dto.ConsultaRequest;
import Consulta_Medica.example.Hospital.exception.ResourceNotFoundException;
import Consulta_Medica.example.Hospital.model.Consulta;
import Consulta_Medica.example.Hospital.model.EstadoConsulta;
import Consulta_Medica.example.Hospital.model.Medico;
import Consulta_Medica.example.Hospital.model.Paciente;
import Consulta_Medica.example.Hospital.repository.ConsultaRepository;
import Consulta_Medica.example.Hospital.repository.MedicoRepository;
import Consulta_Medica.example.Hospital.repository.PacienteRepository;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository,
            MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public List<Consulta> listar() {
        return consultaRepository.findAll();
    }

    public List<Consulta> listarPorPaciente(Long pacienteId) {
        return consultaRepository.findByPacienteId(pacienteId);
    }

    public List<Consulta> listarPorMedico(Long medicoId) {
        return consultaRepository.findByMedicoId(medicoId);
    }

    public List<Consulta> listarPorRangoFecha(LocalDateTime desde, LocalDateTime hasta) {
        return consultaRepository.findByFechaHoraBetween(desde, hasta);
    }

    public Consulta obtener(Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consulta no encontrada con id " + id));
    }

    public Consulta crear(ConsultaRequest request) {
        Consulta consulta = new Consulta();
        aplicarDatos(consulta, request);
        return consultaRepository.save(consulta);
    }

    public Consulta actualizar(Long id, ConsultaRequest request) {
        Consulta consulta = obtener(id);
        aplicarDatos(consulta, request);
        return consultaRepository.save(consulta);
    }

    public void eliminar(Long id) {
        Consulta consulta = obtener(id);
        consultaRepository.delete(consulta);
    }

    private void aplicarDatos(Consulta consulta, ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Paciente no encontrado con id " + request.getPacienteId()));
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Médico no encontrado con id " + request.getMedicoId()));

        consulta.setPaciente(paciente);
        consulta.setMedico(medico);
        consulta.setFechaHora(request.getFechaHora());
        consulta.setMotivo(request.getMotivo());
        consulta.setDiagnostico(request.getDiagnostico());
        consulta.setTratamiento(request.getTratamiento());
        consulta.setEstado(request.getEstado() != null ? request.getEstado() : EstadoConsulta.PROGRAMADA);
    }
}
