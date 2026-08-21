package Consulta_Medica.example.Hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Consulta_Medica.example.Hospital.model.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByEspecialidadId(Long especialidadId);
}
