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
@Table(name = "tipoproducto")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class TipoProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre_tp;

    @OneToMany(mappedBy = "tipoproducto", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("tipoproducto-producto")
    private List<Producto> productos;
}
