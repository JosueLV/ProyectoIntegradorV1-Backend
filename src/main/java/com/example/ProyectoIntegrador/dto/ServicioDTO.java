package com.example.ProyectoIntegrador.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServicioDTO {
    private Long id;
    private Long idChofer;
    private Long idEmpresa;
    private LocalDate fecha_llegada;
    private String estado;


}
