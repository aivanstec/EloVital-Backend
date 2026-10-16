package com.br.elovital_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "medico")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Medico extends Usuario{

    @Column(nullable = false, unique = true, length = 50)
    private String crm;

    @ManyToOne
    @JoinColumn(name = "especialidade")
    private Especialidade especialidade;

    @ManyToOne
    @JoinColumn(name = "unidade_saude")
    private UnidadeSaude unidadeSaude;
}
