package com.infnet.TP3_DSSB.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Funcionario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    @Email @NotBlank
    private String email;

    @Positive @NotNull
    private Double salario;

    @ManyToOne(optional = false)
    private Departamento departamento;
}
