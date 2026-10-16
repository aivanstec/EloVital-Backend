package com.br.elovital_backend.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record HorarioDisponivelRequest(

        @NotNull(message = "Data é obrigatória")
        LocalDate data,

        @NotNull(message = "Horário inícial é obrigatório")
        LocalTime inicio,

        @NotNull(message = "Horário de término é obrigatório")
        LocalTime termino
) {}
