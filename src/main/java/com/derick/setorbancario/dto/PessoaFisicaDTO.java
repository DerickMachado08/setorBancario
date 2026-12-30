package com.derick.setorbancario.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PessoaFisicaDTO extends ClienteDTO {
    @NotBlank
    private String nome;

    @NotBlank
    private String cpf;

    private LocalDate data_Nascimento;
}
