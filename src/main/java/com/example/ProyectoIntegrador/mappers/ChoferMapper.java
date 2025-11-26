package com.example.ProyectoIntegrador.mappers;

import com.example.ProyectoIntegrador.dto.ChoferDTO;
import com.example.ProyectoIntegrador.entity.Chofer;
import com.example.ProyectoIntegrador.mappers.base.BaseMappers;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ServicioMapper.class})
public interface ChoferMapper extends BaseMappers<Chofer, ChoferDTO> {

    @Override
    @Mapping(target = "servicios", source = "servicios")
    ChoferDTO toDTO(Chofer chofer);

    @Override
    @Mapping(target = "servicios", source = "servicios")
    Chofer toEntity(ChoferDTO choferDTO);
}
