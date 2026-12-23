package com.derick.setorbancario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "PessoaFisica")
@Entity

public class PessoaFisica extends Cliente{

    @NotBlank
    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @NotBlank
    @Column(name = "cpf", unique = true, nullable = false, length = 11)
    private String cpf;

    @Column(name = "data_Nascimento", nullable = false)
    private LocalDate data_Nascimento;

}
