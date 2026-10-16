package com.br.elovital_backend.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record AgendarConsultaRequest(

        @NotNull(message = "O ID do médico é obrigatório")
        Long medico,

        @NotNull(message = "Data da consulta é obrigatória")
        LocalDate data,

        @NotNull(message = "Horário é obrigatório")
        LocalTime inicio
) {
}
