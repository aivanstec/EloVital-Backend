package com.br.elovital_backend.controller;

import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/cadastro/medico")
    public ResponseEntity<MedicoResponse> cadastrarMedico(@Valid @RequestBody MedicoCadastroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.cadastrarMedico(request));
    }

    @PostMapping("/cadastro/paciente")
    public ResponseEntity<PacienteResponse> CadastrarPaciente(@Valid @RequestBody PacienteCadastroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.cadastrarPaciente(request));
    }

    @PatchMapping("/alterar-senha/{id}")
    public ResponseEntity<Void> alterarSenha(@PathVariable Long id, @Valid @RequestBody AlterarSenhaRequest request) {
        authService.alterarSenha(id, request);
        return ResponseEntity.noContent().build();
    }
}