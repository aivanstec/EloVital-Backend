
package com.br.elovital_backend.service;

import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.entity.*;
import com.br.elovital_backend.exception.RecursoException;
import com.br.elovital_backend.exception.RegraNegocio;
import com.br.elovital_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendaService {

    private final AgendaRepository agendaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public AgendaResponse agendarConsulta(
            Long pacienteId,
            AgendarConsultaRequest request) {

        if (pacienteId == null ||
                request == null ||
                request.medico() == null ||
                request.data() == null ||
                request.inicio() == null) {

            throw new RegraNegocio(
                    "Paciente, médico, data e horário são obrigatórios!"
            );
        }

        LocalTime inicioConsulta = request.inicio();
        LocalTime fimConsulta = inicioConsulta.plusMinutes(30);

        LocalDateTime dataHoraConsulta =
                request.data().atTime(inicioConsulta);

        if (!dataHoraConsulta.isAfter(LocalDateTime.now())) {
            throw new RegraNegocio(
                    "Não é permitido agendar consultas no passado!"
            );
        }

        if (!fimConsulta.isAfter(inicioConsulta)) {
            throw new RegraNegocio(
                    "A consulta não pode ultrapassar a meia-noite!"
            );
        }

        Medico medico = medicoRepository
                .findById(request.medico())
                .orElseThrow(() ->
                        new RecursoException(
                                "Médico não encontrado!"
                        )
                );

        Paciente paciente = pacienteRepository
                .findById(pacienteId)
                .orElseThrow(() ->
                        new RecursoException(
                                "Paciente não encontrado!"
                        )
                );

        boolean horarioOcupado = agendaRepository
                .existsByMedicoIdAndDataAndStatusAndInicioLessThanAndFimGreaterThan(
                        request.medico(),
                        request.data(),
                        Status.AGENDADO,
                        fimConsulta,
                        inicioConsulta
                );

        if (horarioOcupado) {
            throw new RegraNegocio(
                    "Já existe uma consulta agendada nesse intervalo!"
            );
        }

        Agenda agenda = new Agenda();

        agenda.setMedico(medico);
        agenda.setPaciente(paciente);
        agenda.setData(request.data());
        agenda.setInicio(inicioConsulta);
        agenda.setFim(fimConsulta);
        agenda.setStatus(Status.AGENDADO);

        return AgendaResponse.from(
                agendaRepository.save(agenda)
        );
    }

    public List<AgendaResponse> listarAgendas(Long medicoId) {

        return agendaRepository
                .findByMedicoId(medicoId)
                .stream()
                .map(AgendaResponse::from)
                .toList();
    }

    public List<AgendaResponse> listarConsultas(Long pacienteId) {

        return agendaRepository
                .findByPacienteId(pacienteId)
                .stream()
                .map(AgendaResponse::from)
                .toList();
    }

    public AgendaResponse cancelarConsulta(Long id) {

        Agenda agenda = agendaRepository
                .findById(id)
                .orElseThrow(() ->
                        new RecursoException(
                                "Consulta inexistente!"
                        )
                );

        if (agenda.getStatus() != Status.AGENDADO) {
            throw new RegraNegocio(
                    "Consulta não pode ser cancelada!"
            );
        }

        agenda.setStatus(Status.CANCELADO);

        return AgendaResponse.from(
                agendaRepository.save(agenda)
        );
    }

    public AgendaResponse realizarAtendimento(Long id) {

        Agenda agenda = agendaRepository
                .findById(id)
                .orElseThrow(() ->
                        new RecursoException(
                                "Consulta inexistente!"
                        )
                );

        if (agenda.getStatus() != Status.AGENDADO) {
            throw new RegraNegocio(
                    "Consulta não está agendada!"
            );
        }

        agenda.setStatus(Status.REALIZADO);

        return AgendaResponse.from(
                agendaRepository.save(agenda)
        );
    }
}
