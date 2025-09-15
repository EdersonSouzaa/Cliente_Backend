package com.example.Cliente.repository;

import com.example.Cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;  // <-- precisa desse import

public interface ClienteRepository extends JpaRepository<Cliente, Long> {


}
