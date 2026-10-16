package com.br.elovital_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "especialidade")
public class Especialidade {

    @Id
    @Column(length = 10)
    private String rqe;

    @Column(nullable = false, length = 100)
    private String descricao;
}
