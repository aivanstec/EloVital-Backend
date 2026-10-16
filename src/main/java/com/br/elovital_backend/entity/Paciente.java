package com.br.elovital_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "paciente")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Paciente extends Usuario {

}