package com.br.elovital_backend.dto;

import jakarta.validation.constraints.*;
public record LoginRequest (

        @NotBlank(message = "CPF ou e-mail é obrigatório")
        String login,

        @NotBlank(message = "Sanha é obrigatória")
        String senha
) {}
