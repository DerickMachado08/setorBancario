package com.derick.setorbancario.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PessoaJuridicaDTO extends ClienteDTO{
    @NotBlank
    private String nomeDaEmpresa;

    @NotBlank
    private String cnpj;
}
