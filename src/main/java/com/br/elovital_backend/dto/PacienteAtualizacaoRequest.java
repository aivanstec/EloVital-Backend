package com.br.elovital_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PacienteAtualizacaoRequest(

        @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
        String nome,

        @Email(message = "E-mail inválido")
        String email,

        @Pattern(regexp = "\\d{10,11}", message = "Telefone inválido")
        String telefone,

        LocalDate dataNascimento,

        String endereco
) {}
