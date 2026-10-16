package com.br.elovital_backend.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MedicoAtualizacaoRequest(

        @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
        String nome,

        @Email(message = "E-mail inválido")
        String email,

        @Pattern(regexp = "\\d{10,11}", message = "Telefone inválido")
        String telefone,

        LocalDate dataNascimento,

        Long unidadeSaude,

        String endereco
) {}
