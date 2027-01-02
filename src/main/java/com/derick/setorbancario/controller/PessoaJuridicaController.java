package com.derick.setorbancario.controller;

import com.derick.setorbancario.dto.PessoaJuridicaDTO;
import com.derick.setorbancario.model.PessoaJuridica;
import com.derick.setorbancario.service.PessoaJuridicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoa-juridica")
public class PessoaJuridicaController {

    @Autowired
    private PessoaJuridicaService pessoaJuridicaService;

    @PostMapping("/cadastro")
    public ResponseEntity<PessoaJuridica> cadastroPessoaJuridica(@RequestBody PessoaJuridicaDTO dto){

        PessoaJuridica pessoaJuridica = pessoaJuridicaService.cadastroPessoaJuridica(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(pessoaJuridica);
    }
}
