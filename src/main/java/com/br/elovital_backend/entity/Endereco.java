package com.br.elovital_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "endereco")
public class Endereco {

    @Id
    @Column(length = 9)
    private String cep;

    @Column(nullable = false)
    private String rua;

    private String numero;

    @Column(nullable = false)
    private String bairro;

    @ManyToOne
    @JoinColumn(name = "cidade_id")
    private Cidade cidade;
}
