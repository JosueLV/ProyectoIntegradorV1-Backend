package com.example.ProyectoIntegrador.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class ChoferDTO {

private Long id;
private String nombre;

private List<ServicioDTO> servicios;

}
