package com.pasteleriamilsabores.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String rut_cliente;

    @Column(nullable=false)
    private String dv_cliente;

    @Column(nullable=false)
    private String email_cliente;

    @Column(nullable = false)
    private String nombre_cliente;

    @Column(nullable = true)
    private String apellidos;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("cliente-pedido")
    private List<Pedido> pedidos;

}



/*
 * 
 * {
    "rut_cliente": "12345678",
    "dv_cliente": "9",
    "email_cliente": "cristobal",
    "nombre_cliente": "cr",
    "apellidos": "bleh"
}
 */