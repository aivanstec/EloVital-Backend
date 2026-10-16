package com.br.elovital_backend.dto;

import jakarta.validation.constraints.NotBlank;

public record RealizarAtendimentoRequest(

        @NotBlank(message = "O diagnóstico é obrigatório")
        String diagnostico,

        String observacoes,

        String prescricao,

        String pedideExame
) {}
