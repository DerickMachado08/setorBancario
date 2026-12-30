package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaJuridicaDTO;
import com.derick.setorbancario.enumerated.StatusCliente;
import com.derick.setorbancario.exception.DuplicateResourceException;
import com.derick.setorbancario.model.PessoaJuridica;
import com.derick.setorbancario.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

public class PessoaJuridicaService {

    @Autowired
    private ClienteRepository clienteRepository;

    private PessoaJuridica pessoaJuridica;

    public PessoaJuridica cadastroPessoaJuridica(PessoaJuridicaDTO dto){
        if(clienteRepository.existsByEmail(dto.getEmail())){
            throw new DuplicateResourceException("Email já existente");
        }

        if (clienteRepository.existsByCnpj(dto.getCnpj())){
            throw new DuplicateResourceException("CNPJ existente");
        }

        PessoaJuridica pessoaJuridica = new PessoaJuridica();

        pessoaJuridica.setNomeDaEmpresa( dto.getNomeDaEmpresa());
        pessoaJuridica.setEmail(dto.getEmail());
        pessoaJuridica.setPassword(dto.getPassword());
        pessoaJuridica.setCnpj(dto.getCnpj());
        pessoaJuridica.setData_cadastro(LocalDateTime.now());
        pessoaJuridica.setTelefone(dto.getTelefone());
        pessoaJuridica.setStatus(StatusCliente.ATIVO);

        return clienteRepository.save(pessoaJuridica);
    }
}
