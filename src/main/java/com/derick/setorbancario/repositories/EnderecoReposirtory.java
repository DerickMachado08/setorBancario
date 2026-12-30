package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.Administrador;
import com.derick.setorbancario.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoReposirtory extends JpaRepository<Endereco, Integer> {
}
