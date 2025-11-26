package com.example.ProyectoIntegrador.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "CHOFER")
public class Chofer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOMBRE", nullable = true, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "chofer", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Servicio> servicios;



}
