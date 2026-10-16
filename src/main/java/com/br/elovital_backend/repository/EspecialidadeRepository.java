package com.br.elovital_backend.repository;

import com.br.elovital_backend.entity.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EspecialidadeRepository extends JpaRepository<Especialidade, String> {

    Optional<Especialidade> findByDescricao(String descricao);

    List<Especialidade> findByDescricaoContainingIgnoreCase(String descricao);

    boolean existsByDescricao(String descricao);

}