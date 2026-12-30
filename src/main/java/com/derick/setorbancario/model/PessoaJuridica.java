package com.derick.setorbancario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "PessoaJuridica")
@Entity
public class PessoaJuridica extends Cliente {

    @NotBlank
    @Column(name = "nomeDaEmpresa", unique = true, nullable = false)
    private String nomeDaEmpresa;

    @NotBlank
    @Column(name = "cnpj", unique = true, nullable = false)
    private String cnpj;


}
