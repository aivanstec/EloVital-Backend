package com.br.elovital_backend.controller;

import com.br.elovital_backend.entity.*;
import com.br.elovital_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class CadastroBaseController {

    private final EspecialidadeRepository especialidadeRepository;
    private final UnidadeSaudeRepository unidadeSaudeRepository;
    private final CidadeRepository cidadeRepository;
    private final EstadoRepository estadoRepository;

    @GetMapping("/especialidades")
    public ResponseEntity<List<Especialidade>> listarEspecialidades() {
        return ResponseEntity.ok(especialidadeRepository.findAll());
    }

    @GetMapping("/unidades")
    public ResponseEntity<List<UnidadeSaude>> listarUnidadesSaude() {
        return ResponseEntity.ok(unidadeSaudeRepository.findAll());
    }

    @GetMapping("/unidades/cidade/{cidade}")
    public ResponseEntity<List<UnidadeSaude>> listarUnidadesSaudePorCidade(@PathVariable Long cidade) {
        return ResponseEntity.ok(unidadeSaudeRepository.findByEnderecoCidadeId(cidade));
    }

    @GetMapping("/cidades")
    public ResponseEntity<List<Cidade>> listarCidades() {
        return ResponseEntity.ok(cidadeRepository.findAll());
    }

    @GetMapping("/cidades/estado/{estado}")
    public ResponseEntity<List<Cidade>> listarCidadesPorEstado(@PathVariable Long estado) {
        return ResponseEntity.ok(cidadeRepository.findByEstadoId(estado));
    }

    @GetMapping("/estados")
    public ResponseEntity<List<Estado>> listarEstados() {
        return ResponseEntity.ok(estadoRepository.findAll());
    }
}