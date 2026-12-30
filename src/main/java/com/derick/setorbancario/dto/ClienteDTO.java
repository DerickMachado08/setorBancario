package com.derick.setorbancario.dto;

import com.derick.setorbancario.enumerated.TipoCliente;
import jakarta.validation.constraints.NotNull;

public class ClienteDTO extends UsuarioDTO{
    @NotNull(message = "O tipo de cliente é obrigatório")
    private TipoCliente tipoCliente;
}
