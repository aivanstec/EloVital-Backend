package com.br.elovital_backend.controller;

import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.service.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<MedicoResponse>> listarMedicos() {
        return ResponseEntity.ok(medicoService.listarMedico());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponse> buscarMedicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.buscarMedicoPorId(id));
    }

    @GetMapping("/especialidade/{rqe}")
    public ResponseEntity<List<MedicoResponse>> listarMedicosPorEspecialidade(@PathVariable String rqe) {
        return ResponseEntity.ok(medicoService.listarMedicosPorEspecialidade(rqe));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponse> atualizarMedico(@PathVariable Long id, @Valid @RequestBody MedicoAtualizacaoRequest request) {
        return ResponseEntity.ok(medicoService.atualizarMedico(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMedico(@PathVariable Long id) {
        medicoService.deletarMedico(id);
        return ResponseEntity.noContent().build();
    }
}
