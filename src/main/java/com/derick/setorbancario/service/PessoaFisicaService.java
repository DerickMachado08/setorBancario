package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaFisicaDTO;
import com.derick.setorbancario.enumerated.StatusCliente;
import com.derick.setorbancario.enumerated.TipoCliente;
import com.derick.setorbancario.exception.DuplicateResourceException;
import com.derick.setorbancario.model.PessoaFisica;
import com.derick.setorbancario.repositories.ClienteRepository;
import com.derick.setorbancario.repositories.PessoaFisicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PessoaFisicaService {
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PessoaFisicaRepository pessoaFisicaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public PessoaFisica CadastrarPessoaFisica(PessoaFisicaDTO pessoaFisicaDTO){

        if (clienteRepository.existsByEmail(pessoaFisicaDTO.getEmail())){
            throw new DuplicateResourceException("Email existente");
        }

        if (pessoaFisicaRepository.existsByCpf(pessoaFisicaDTO.getCpf())){
            throw new DuplicateResourceException("CPF existente");
        }

        PessoaFisica pessoaFisica = new PessoaFisica();

        pessoaFisica.setNome(pessoaFisicaDTO.getNome());
        pessoaFisica.setEmail(pessoaFisicaDTO.getEmail());
        pessoaFisica.setPassword(passwordEncoder.encode(pessoaFisicaDTO.getPassword()));
        pessoaFisica.setCpf(pessoaFisicaDTO.getCpf());
        pessoaFisica.setData_cadastro(LocalDateTime.now());
        pessoaFisica.setTelefone(pessoaFisicaDTO.getTelefone());
        pessoaFisica.setData_Nascimento(pessoaFisicaDTO.getData_Nascimento());
        pessoaFisica.setStatus(StatusCliente.ATIVO);
        pessoaFisica.setTipo_cliente(TipoCliente.PESSOA_FISICA);

        return clienteRepository.save(pessoaFisica);

    }
}
