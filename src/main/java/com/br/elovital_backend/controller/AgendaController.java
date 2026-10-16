package com.br.elovital_backend.controller;

import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.service.AgendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agenda")
@RequiredArgsConstructor
public class AgendaController {

    private final AgendaService agendaService;

    @PostMapping("/agendar/{pacienteId}")
    public ResponseEntity<AgendaResponse> agendarConsulta(@PathVariable Long pacienteId, @Valid @RequestBody AgendarConsultaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agendaService.agendarConsulta(pacienteId, request));
    }

    @GetMapping("/medico/{medicoId}")
    public ResponseEntity<List<AgendaResponse>> listarAgendas(@PathVariable Long medicoId) {
        return ResponseEntity.ok(agendaService.listarAgendas(medicoId));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<AgendaResponse>> listarConsultas(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(agendaService.listarConsultas(pacienteId));
    }

    @PatchMapping("/cancelar/{id}")
    public ResponseEntity<AgendaResponse> cancelarConsulta(@PathVariable Long id) {
        return ResponseEntity.ok(agendaService.cancelarConsulta(id));
    }

    @PatchMapping("/realizar/{id}")
    public ResponseEntity<AgendaResponse> realizarAtendimento(@PathVariable Long id) {
        return ResponseEntity.ok(agendaService.realizarAtendimento(id));
    }
}