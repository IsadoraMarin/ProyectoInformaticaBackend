package com.pasteleriamilsabores.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pasteleriamilsabores.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {


    @Query(value = "SELECT * from pedido where fecha BETWEEN ?1 AND ?2;", nativeQuery=true)
    List<Pedido> findByFechas(String fechaIni, String fechaFin);
}
