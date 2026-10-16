
package com.br.elovital_backend.repository;

import com.br.elovital_backend.entity.Agenda;
import com.br.elovital_backend.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface AgendaRepository extends JpaRepository<Agenda, Long> {

    List<Agenda> findByMedicoId(Long medicoId);

    List<Agenda> findByMedicoIdAndData(
            Long medicoId,
            LocalDate data
    );

    List<Agenda> findByPacienteId(Long pacienteId);

    List<Agenda> findByPacienteIdAndStatus(
            Long pacienteId,
            Status status
    );

    boolean existsByMedicoIdAndDataAndInicioAndStatus(
            Long medicoId,
            LocalDate data,
            LocalTime inicio,
            Status status
    );

    boolean existsByMedicoIdAndDataAndStatusAndInicioLessThanAndFimGreaterThan(
            Long medicoId,
            LocalDate data,
            Status status,
            LocalTime fimNovo,
            LocalTime inicioNovo
    );
}
