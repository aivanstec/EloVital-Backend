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
public class MedicoService {

    private final MedicoRepository medicoRepository;
    private final EnderecoRepository enderecoRepository;
    private final UnidadeSaudeRepository unidadeSaudeRepository;

    public List<MedicoResponse> listarMedico(){
        return medicoRepository.findAll().stream().map(MedicoResponse::fromEntity).toList();
    }

    public List<MedicoResponse> listarMedicosPorEspecialidade(String especialidade) {
        return medicoRepository.findByEspecialidadeRqe(especialidade).stream().map(MedicoResponse::fromEntity).toList();    }

    public MedicoResponse buscarMedicoPorId(Long id) {
        Medico medico = medicoRepository.findById(id).orElseThrow(() -> new RecursoException("Médico não  encontrado!"));
        return MedicoResponse.fromEntity(medico);
    }

    public MedicoResponse atualizarMedico(Long id, MedicoAtualizacaoRequest request) {
        Medico medico = medicoRepository.findById(id).orElseThrow(() -> new RecursoException("Médico não  encontrado!"));

        if (request.nome() != null) medico.setNome(request.nome());
        if (request.email() != null) medico.setEmail(request.email());
        if (request.telefone() != null) medico.setTelefone(request.telefone());
        if (request.dataNascimento() != null) medico.setDataNascimento(request.dataNascimento());

        if (request.unidadeSaude() != null) {
            UnidadeSaude unidadeSaude = unidadeSaudeRepository.findById(request.unidadeSaude()).orElseThrow(() -> new RecursoException("Unidade de saúde não encontrada!"));
            medico.setUnidadeSaude(unidadeSaude);
        }

        if (request.endereco() != null) {
            Endereco endereco = enderecoRepository.findById(request.endereco()).orElseThrow(() -> new RecursoException("Endereço não encontrado!"));
            medico.setEndereco(endereco);
        }

        return MedicoResponse.fromEntity(medicoRepository.save(medico));
    }

    public void deletarMedico(Long id) {
        if (!medicoRepository.existsById(id)) {
            throw new RecursoException("Médico não encontrado!");
        }
        medicoRepository.deleteById(id);
    }
}
