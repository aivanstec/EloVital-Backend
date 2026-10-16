package com.br.elovital_backend.dto;

import com.br.elovital_backend.entity.Paciente;

public record PacienteResponse(
        Long id,
        String nome,
        String cpf,
        String email,
        String telefone,
        String endereco
) {
    public static PacienteResponse fromEntity(Paciente paciente) {
        return new PacienteResponse(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCpf(),
                paciente.getEmail(),
                paciente.getTelefone(),
                paciente.getEndereco() != null ? paciente.getEndereco().getCep() : null
        );
    }
}
