package com.br.elovital_backend.repository;

import com.br.elovital_backend.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Optional<Medico> findByCrm(String crm);

    boolean existsByCrm(String crm);

    List<Medico> findByEspecialidadeRqe(String especialidade);

    List<Medico> findByUnidadeSaudeId(Long unidadeSaude);
}