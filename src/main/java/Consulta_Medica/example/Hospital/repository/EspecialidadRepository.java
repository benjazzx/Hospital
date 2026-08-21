package Consulta_Medica.example.Hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Consulta_Medica.example.Hospital.model.Especialidad;

public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {
}
