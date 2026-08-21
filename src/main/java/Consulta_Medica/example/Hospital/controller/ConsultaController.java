package Consulta_Medica.example.Hospital.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import Consulta_Medica.example.Hospital.dto.ConsultaRequest;
import Consulta_Medica.example.Hospital.model.Consulta;
import Consulta_Medica.example.Hospital.service.ConsultaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @GetMapping
    public List<Consulta> listar(
            @RequestParam(required = false) Long pacienteId,
            @RequestParam(required = false) Long medicoId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {
        if (pacienteId != null) {
            return consultaService.listarPorPaciente(pacienteId);
        }
        if (medicoId != null) {
            return consultaService.listarPorMedico(medicoId);
        }
        if (desde != null && hasta != null) {
            return consultaService.listarPorRangoFecha(desde, hasta);
        }
        return consultaService.listar();
    }

    @GetMapping("/{id}")
    public Consulta obtener(@PathVariable Long id) {
        return consultaService.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consulta crear(@Valid @RequestBody ConsultaRequest request) {
        return consultaService.crear(request);
    }

    @PutMapping("/{id}")
    public Consulta actualizar(@PathVariable Long id, @Valid @RequestBody ConsultaRequest request) {
        return consultaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        consultaService.eliminar(id);
    }
}
