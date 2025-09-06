package com.infnet.TP3_DSSB.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Fornecedor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String razaoSocial;

    @NotBlank
    private String cnpj; // simplificado

    @Email @NotBlank
    private String email;
}
