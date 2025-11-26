package com.example.ProyectoIntegrador.repository;

import com.example.ProyectoIntegrador.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
