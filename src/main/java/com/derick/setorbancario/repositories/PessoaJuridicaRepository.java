package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.PessoaJuridica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaJuridicaRepository extends JpaRepository<PessoaJuridica, Integer> {

    boolean existsByCnpj(String cnpj);
}
