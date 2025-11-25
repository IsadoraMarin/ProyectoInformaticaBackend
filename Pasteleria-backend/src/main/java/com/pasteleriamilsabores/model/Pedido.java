package com.pasteleriamilsabores.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Pedido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_ped;

    @Column(nullable=true)
    private String estado_pedido;

    @Column(nullable=false)
    private LocalDate fecha;

    @Column(nullable=false)
    private String dir;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("pedido-detalle")
    private List<Detalle> detalles;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false, updatable=true, foreignKey = @ForeignKey(name = "fk_ped_cli"))
    @JsonBackReference("cliente-pedido")
    private Cliente cliente;

}

/*
 * 
 * {
  "estado_pedido": "Pendiente",
  "fecha": "2023-03-18",
  "dir": "PO Box 45",
  "cliente": { "id": 1 },
}
 */
