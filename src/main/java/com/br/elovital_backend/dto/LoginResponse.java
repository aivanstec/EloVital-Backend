package com.br.elovital_backend.dto;

public record LoginResponse(
        String totek,
        TipoUsuario tipo,
        String nome
) {}
