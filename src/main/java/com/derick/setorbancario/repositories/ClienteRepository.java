package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    boolean ExistsByEmail(String email);
    boolean ExistsByCpf(String cpf);
}
