package com.derick.setorbancario.controller;

import com.derick.setorbancario.dto.PessoaFisicaDTO;
import com.derick.setorbancario.model.PessoaFisica;
import com.derick.setorbancario.service.ClienteService;
import com.derick.setorbancario.service.PessoaFisicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoa-fisica")
public class PessoaFisicaController {

    @Autowired
    private PessoaFisicaService pessoaFisicaService;

    @PostMapping("/cadastro")
    public ResponseEntity<PessoaFisica> CadastroPessoaFisica(@RequestBody PessoaFisicaDTO dto) {
        PessoaFisica pessoaFisica = pessoaFisicaService.CadastrarPessoaFisica(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(pessoaFisica);
    }
}
