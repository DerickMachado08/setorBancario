package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.PessoaFisica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaFisicaRepository extends JpaRepository<PessoaFisica, Integer> {

    boolean existsByCpf(String cpf);
}
