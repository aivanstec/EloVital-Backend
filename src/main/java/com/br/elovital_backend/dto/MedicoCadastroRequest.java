package com.br.elovital_backend.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record MedicoCadastroRequest(

        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
        String nome,

        @NotBlank(message = "CPF é obrigatório")
        @CPF(message = "CPF inválido")
        String cpf,

        @NotBlank(message = "E-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email,

        @NotBlank(message = "Senha é obrigatória")
        @Size(min = 6 , message = "A senha deve ter no mínimo 6 caracteres")
        String senha,

        @Pattern(regexp = "\\d{10,11}", message = "Telefone inválido")
        String telefone,

        LocalDate dataNascimento,

        @NotBlank(message = "CRM é Obrigatório")
        String crm,

        @NotBlank(message = "A especialidade é obrigatório")
        String especialidade,

        Long unidadeSaude,

        String endereco
) {}
