package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaFisicaDTO;
import com.derick.setorbancario.exception.DuplicateCPF;
import com.derick.setorbancario.exception.DuplicateEmail;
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

        if (clienteRepository.ExistsByEmail(pessoaFisicaDTO.getEmail())){
            throw new DuplicateEmail("Email existente");
        }

        if (clienteRepository.ExistsByCpf(pessoaFisicaDTO.getCpf())){
            throw new DuplicateCPF("CPF existente");
        }

        pessoaFisica.setNome(pessoaFisicaDTO.getNome());
        pessoaFisica.setEmail(pessoaFisicaDTO.getEmail());
        pessoaFisica.setPassword(pessoaFisicaDTO.getPassword());
        pessoaFisica.setCpf(pessoaFisicaDTO.getCpf());
        pessoaFisica.setData_cadastro(LocalDateTime.now());
        pessoaFisica.setTelefone(pessoaFisicaDTO.getTelefone());
        pessoaFisica.setData_Nascimento(pessoaFisicaDTO.getData_Nascimento());

        return clienteRepository.save(pessoaFisica);

    }
}
