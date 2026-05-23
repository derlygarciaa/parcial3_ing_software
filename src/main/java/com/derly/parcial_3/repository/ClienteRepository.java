package com.derly.parcial_3.repository;

import com.derly.parcial_3.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
