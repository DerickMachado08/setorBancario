package com.derick.setorbancario.service;

import com.derick.setorbancario.dto.PessoaFisicaDTO;
import com.derick.setorbancario.exception.DuplicateCPF;
import com.derick.setorbancario.exception.DuplicateEmail;
import com.derick.setorbancario.exception.NotFoundException;
import com.derick.setorbancario.model.Cliente;
import com.derick.setorbancario.model.PessoaFisica;
import com.derick.setorbancario.model.PessoaJuridica;
import com.derick.setorbancario.repositories.ClienteRepository;
import com.derick.setorbancario.repositories.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> buscarTodosClientes() {
        return clienteRepository.findAll();
    }

    public Cliente findById(int id){
        return clienteRepository.findById(id).orElseThrow(() -> new NotFoundException("Id não encontrado"));
    }



}
