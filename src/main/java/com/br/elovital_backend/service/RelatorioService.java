package com.br.elovital_backend.service;

import com.br.elovital_backend.dto.AgendaResponse;
import com.br.elovital_backend.dto.RelatorioResponse;
import com.br.elovital_backend.entity.Agenda;
import com.br.elovital_backend.entity.Status;
import com.br.elovital_backend.exception.RecursoException;
import com.br.elovital_backend.repository.AgendaRepository;
import com.br.elovital_backend.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final AgendaRepository agendaRepository;
    private final MedicoRepository medicoRepository;

    public RelatorioResponse relatorio(long medicoId, String periodo) {
        if (medicoRepository.existsById(medicoId)) {
            throw new RecursoException("Médico não encontrado!");
        }

        LocalDate hoje = LocalDate.now();
        LocalDate dataInicial = switch (periodo == null ? "" : periodo.toUpperCase()) {
            case "HOJE" -> hoje;
            case "MESAL" -> hoje.minusMonths(1);
            case "ANUAL" -> hoje.minusYears(1);
            default -> hoje.minusDays(7);
        };

        List<Agenda> agendas = agendaRepository.findByMedicoId(medicoId).stream().filter(a -> !a.getData().isBefore(dataInicial) && !a.getData().isAfter(hoje)).toList();

        long agendadas = agendas.stream().filter(a -> a.getStatus() == Status.AGENDADO).count();
        long canceladas = agendas.stream().filter(a -> a.getStatus() == Status.CANCELADO).count();
        long realizadas = agendas.stream().filter(a -> a.getStatus() == Status.REALIZADO).count();

        List<AgendaResponse> recentes = agendas.stream().sorted(Comparator.comparing(Agenda::getData).reversed()).limit(5).map(AgendaResponse::from).toList();

        return new RelatorioResponse(agendas.size(), agendadas, canceladas, realizadas, recentes);
    }
}
