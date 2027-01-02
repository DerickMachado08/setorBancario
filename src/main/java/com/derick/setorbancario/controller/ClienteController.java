package com.derick.setorbancario.controller;

import com.derick.setorbancario.model.Cliente;
import com.derick.setorbancario.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("buscar-todos")
    public List<Cliente> findAll() {
        return clienteService.buscarTodosClientes();
    }

    @GetMapping("/{id}")
    public Cliente findById(@PathVariable("id") int id) {
        return clienteService.findById(id);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable("id") int id){
        clienteService.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
