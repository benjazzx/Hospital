package Consulta_Medica.example.Hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Consulta_Medica.example.Hospital.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    boolean existsByRut(String rut);
}
