package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaFisicaDTO;
import com.derick.setorbancario.enumerated.StatusCliente;
import com.derick.setorbancario.exception.DuplicateResourceException;
import com.derick.setorbancario.model.PessoaFisica;
import com.derick.setorbancario.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PessoaFisicaService {
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PessoaFisica pessoaFisica;

    public PessoaFisica CadastrarPessoaFisica(PessoaFisicaDTO pessoaFisicaDTO){

        if (clienteRepository.existsByEmail(pessoaFisicaDTO.getEmail())){
            throw new DuplicateResourceException("Email existente");
        }

        if (clienteRepository.existsByCpf(pessoaFisicaDTO.getCpf())){
            throw new DuplicateResourceException("CPF existente");
        }

        pessoaFisica.setNome(pessoaFisicaDTO.getNome());
        pessoaFisica.setEmail(pessoaFisicaDTO.getEmail());
        pessoaFisica.setPassword(pessoaFisicaDTO.getPassword());
        pessoaFisica.setCpf(pessoaFisicaDTO.getCpf());
        pessoaFisica.setData_cadastro(LocalDateTime.now());
        pessoaFisica.setTelefone(pessoaFisicaDTO.getTelefone());
        pessoaFisica.setData_Nascimento(pessoaFisicaDTO.getData_Nascimento());
        pessoaFisica.setStatus(StatusCliente.ATIVO);

        return clienteRepository.save(pessoaFisica);

    }
}
