package com.pasteleriamilsabores.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pasteleriamilsabores.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    

}
