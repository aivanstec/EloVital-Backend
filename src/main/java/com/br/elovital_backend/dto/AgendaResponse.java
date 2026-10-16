package com.br.elovital_backend.dto;

import com.br.elovital_backend.entity.Agenda;

import java.time.LocalDate;
import java.time.LocalTime;

public record AgendaResponse(
        Long id,
        LocalDate data,
        LocalTime inicio,
        LocalTime fim,
        String status,
        String medico,
        String especialidade,
        String paciente
) {
    public static  AgendaResponse from(Agenda agenda) {
        return new AgendaResponse(
                agenda.getId(),
                agenda.getData(),
                agenda.getInicio(),
                agenda.getFim(),
                agenda.getStatus().name(),
                agenda.getMedico().getNome(),
                agenda.getMedico().getEspecialidade() != null ? agenda.getMedico().getEspecialidade().getDescricao() : null,
                agenda.getPaciente() != null ? agenda.getPaciente().getNome() : null
        );
    }
}
