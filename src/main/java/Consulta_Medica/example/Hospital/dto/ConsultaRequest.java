package Consulta_Medica.example.Hospital.dto;

import java.time.LocalDateTime;

import Consulta_Medica.example.Hospital.model.EstadoConsulta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConsultaRequest {

    @NotNull
    private Long pacienteId;

    @NotNull
    private Long medicoId;

    @NotNull
    private LocalDateTime fechaHora;

    @NotBlank
    private String motivo;

    private String diagnostico;

    private String tratamiento;

    private EstadoConsulta estado;
}
