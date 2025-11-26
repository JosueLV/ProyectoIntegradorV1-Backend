package com.example.ProyectoIntegrador.mappers;

import com.example.ProyectoIntegrador.dto.ServicioDTO;
import com.example.ProyectoIntegrador.entity.Servicio;
import com.example.ProyectoIntegrador.mappers.base.BaseMappers;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServicioMapper extends BaseMappers<Servicio, ServicioDTO> {

    @Override
    @Mapping(source = "chofer.id", target = "idChofer")
    @Mapping(source = "empresa.id", target = "idEmpresa")
    ServicioDTO toDTO(Servicio servicio);

    @Override
    @Mapping(target = "chofer", ignore = true)
    @Mapping(target = "empresa", ignore = true)
    Servicio toEntity(ServicioDTO servicioDTO);
}

