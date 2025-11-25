package com.pasteleriamilsabores.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.pasteleriamilsabores.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
}