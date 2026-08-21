package Consulta_Medica.example.Hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Consulta_Medica.example.Hospital.exception.ResourceNotFoundException;
import Consulta_Medica.example.Hospital.model.Paciente;
import Consulta_Medica.example.Hospital.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public Paciente obtener(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id " + id));
    }

    public Paciente crear(Paciente paciente) {
        if (pacienteRepository.existsByRut(paciente.getRut())) {
            throw new IllegalArgumentException("Ya existe un paciente con el rut " + paciente.getRut());
        }
        return pacienteRepository.save(paciente);
    }

    public Paciente actualizar(Long id, Paciente datos) {
        Paciente paciente = obtener(id);
        paciente.setNombre(datos.getNombre());
        paciente.setApellido(datos.getApellido());
        paciente.setRut(datos.getRut());
        paciente.setFechaNacimiento(datos.getFechaNacimiento());
        paciente.setTelefono(datos.getTelefono());
        paciente.setEmail(datos.getEmail());
        paciente.setDireccion(datos.getDireccion());
        return pacienteRepository.save(paciente);
    }

    public void eliminar(Long id) {
        Paciente paciente = obtener(id);
        pacienteRepository.delete(paciente);
    }
}
