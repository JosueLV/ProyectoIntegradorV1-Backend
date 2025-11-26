package com.example.ProyectoIntegrador.mappers;

import com.example.ProyectoIntegrador.dto.EmpresaDTO;
import com.example.ProyectoIntegrador.entity.Empresa;
import com.example.ProyectoIntegrador.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMapper extends BaseMappers<Empresa, EmpresaDTO> {

}
