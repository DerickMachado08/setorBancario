package com.derick.setorbancario.repositories;

import com.derick.setorbancario.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Administrador, Integer> {
}
