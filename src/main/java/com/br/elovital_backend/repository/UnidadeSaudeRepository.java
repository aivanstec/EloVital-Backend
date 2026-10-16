package com.br.elovital_backend.repository;

import com.br.elovital_backend.entity.UnidadeSaude;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UnidadeSaudeRepository extends JpaRepository<UnidadeSaude, Long> {

    List<UnidadeSaude> findByNomeContainingIgnoreCase(String nome);

    Optional<UnidadeSaude> findByNome(String nome);

    List<UnidadeSaude> findByEnderecoCidadeId(Long id);

    List<UnidadeSaude> findByEnderecoCidadeEstadoId(Long estado);

    boolean existsByNome(String nome);


}