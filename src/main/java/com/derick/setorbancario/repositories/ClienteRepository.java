package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    boolean existsByEmail(String email);

    Optional<Cliente> findByEmail(String email);
    Optional<Cliente> findByPassword(String password);
}
