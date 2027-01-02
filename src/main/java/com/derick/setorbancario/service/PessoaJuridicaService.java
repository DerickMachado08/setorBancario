package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaJuridicaDTO;
import com.derick.setorbancario.enumerated.StatusCliente;
import com.derick.setorbancario.enumerated.TipoCliente;
import com.derick.setorbancario.exception.DuplicateResourceException;
import com.derick.setorbancario.model.PessoaJuridica;
import com.derick.setorbancario.repositories.ClienteRepository;
import com.derick.setorbancario.repositories.PessoaJuridicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PessoaJuridicaService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PessoaJuridicaRepository pessoaJuridicaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public PessoaJuridica cadastroPessoaJuridica(PessoaJuridicaDTO dto){
        if(clienteRepository.existsByEmail(dto.getEmail())){
            throw new DuplicateResourceException("Email já existente");
        }

        if (pessoaJuridicaRepository.existsByCnpj(dto.getCnpj())){
            throw new DuplicateResourceException("CNPJ existente");
        }

        PessoaJuridica pessoaJuridica = new PessoaJuridica();

        pessoaJuridica.setNomeDaEmpresa( dto.getNomeDaEmpresa());
        pessoaJuridica.setEmail(dto.getEmail());
        pessoaJuridica.setPassword(passwordEncoder.encode(dto.getPassword()));
        pessoaJuridica.setCnpj(dto.getCnpj());
        pessoaJuridica.setData_cadastro(LocalDateTime.now());
        pessoaJuridica.setTelefone(dto.getTelefone());
        pessoaJuridica.setStatus(StatusCliente.ATIVO);
        pessoaJuridica.setTipo_cliente(TipoCliente.PESSOA_JURIDICA);

        return clienteRepository.save(pessoaJuridica);
    }
}
