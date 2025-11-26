package com.example.ProyectoIntegrador.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "SERVICIO")
public class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    // Relación con Chofer
    @ManyToOne
    @JoinColumn(name = "ID_CHOFER", nullable = false)
    private Chofer chofer;

    // Relación con Empresa
    @ManyToOne
    @JoinColumn(name = "ID_EMPRESA", nullable = false)
    private Empresa empresa;

    @Column(name = "FECHA_LLEGADA")
    private LocalDate fecha_llegada;


    @Column(name = "ESTADO", length = 30)
    private String estado;
}
