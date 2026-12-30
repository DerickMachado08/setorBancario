package com.derick.setorbancario.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PessoaJuridica extends ClienteDTO{
    @NotBlank
    private String nomeDaEmpresa;

    @NotBlank
    private String cnpj;
}
