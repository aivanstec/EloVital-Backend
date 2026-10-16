package com.br.elovital_backend.repository;

import com.br.elovital_backend.entity.Cidade;
import com.br.elovital_backend.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, String> {
    List<Endereco> findByCidade(Cidade cidade);

    List<Endereco> findByCidadeId(Long cidadeId);
}
