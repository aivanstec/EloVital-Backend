package com.br.elovital_backend.dto;

import java.util.List;

public record RelatorioResponse(
        long totalConsultas,
        long consultasAgendadas,
        long consultasCanceladas,
        long consultasRealizadas,
        List<AgendaResponse> relatoriosRecentes
) {}