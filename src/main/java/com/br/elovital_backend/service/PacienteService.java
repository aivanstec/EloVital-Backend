package com.br.elovital_backend.service;

import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.entity.*;
import com.br.elovital_backend.exception.RecursoException;
import com.br.elovital_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final EnderecoRepository enderecoRepository;

    public List<PacienteResponse> listarPaciente() {
        return pacienteRepository.findAll().stream().map(PacienteResponse::fromEntity).toList();
    }

    public PacienteResponse buscarPaciente(Long id) {
        Paciente paciente = pacienteRepository.findById(id).orElseThrow(() -> new RecursoException("Paciente não  encontrado!"));
        return PacienteResponse.fromEntity(paciente);
    }

    public PacienteResponse AtualizarPaciente(Long id, PacienteAtualizacaoRequest request) {
        Paciente paciente = pacienteRepository.findById(id).orElseThrow(() -> new RecursoException("Paciente não  encontrado!"));

        if (request.nome() != null) paciente.setNome(request.nome());
        if (request.email() != null) paciente.setEmail(request.email());
        if (request.telefone() != null) paciente.setTelefone(request.telefone());
        if (request.dataNascimento() != null) paciente.setDataNascimento(request.dataNascimento());

        if (request.endereco() != null) {
            Endereco endereco = enderecoRepository.findById(request.endereco()).orElseThrow(() -> new RecursoException("Endereço não encontrado!"));
            paciente.setEndereco(endereco);
        }

        return PacienteResponse.fromEntity(pacienteRepository.save(paciente));
    }

    public void deletarPaciente(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new RecursoException("Paciente não encontrado!");
        }
        pacienteRepository.deleteById(id);
    }
}