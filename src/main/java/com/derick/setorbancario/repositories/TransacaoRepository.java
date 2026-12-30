package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.Administrador;
import com.derick.setorbancario.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Integer> {
}
