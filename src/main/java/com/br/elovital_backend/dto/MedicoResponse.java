package com.br.elovital_backend.dto;

import com.br.elovital_backend.entity.Medico;

public record MedicoResponse(
        Long id,
        String nome,
        String cpf,
        String email,
        String telefone,
        String crm,
        String especialidade,
        String unidadeSaude,
        String Endereco
) {
    public static  MedicoResponse fromEntity(Medico medico) {
        return new MedicoResponse(
                medico.getId(),
                medico.getNome(),
                medico.getCpf(),
                medico.getEmail(),
                medico.getTelefone(),
                medico.getCrm(),
                medico.getEspecialidade() != null ? medico.getEspecialidade().getDescricao() : null,
                medico.getUnidadeSaude() != null ? medico.getUnidadeSaude().getNome() : null,
                medico.getEndereco() != null ? medico.getEndereco().getCep() : null
        );
    }
}
