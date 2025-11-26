package com.example.ProyectoIntegrador.service.impl;


import com.example.ProyectoIntegrador.controller.exceptions.ResourceNotFoundException;
import com.example.ProyectoIntegrador.dto.ServicioDTO;
import com.example.ProyectoIntegrador.entity.Chofer;
import com.example.ProyectoIntegrador.entity.Empresa;
import com.example.ProyectoIntegrador.entity.Servicio;
import com.example.ProyectoIntegrador.mappers.ServicioMapper;
import com.example.ProyectoIntegrador.repository.ChoferRepository;
import com.example.ProyectoIntegrador.repository.EmpresaRepository;
import com.example.ProyectoIntegrador.repository.ServicioRepository;
import com.example.ProyectoIntegrador.service.service.ServicioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;
    private final ServicioMapper servicioMapper;
    private final ChoferRepository choferRepository;
    private final EmpresaRepository empresaRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository, ServicioMapper servicioMapper, ChoferRepository choferRepository, EmpresaRepository empresaRepository) {
        this.servicioRepository = servicioRepository;
        this.servicioMapper = servicioMapper;
        this.choferRepository = choferRepository;
        this.empresaRepository = empresaRepository;
    }

    @Override
    public ServicioDTO create(ServicioDTO servicioDTO) throws ServiceException {
        if (servicioDTO == null) {
            throw new IllegalArgumentException("El servicio no puede ser nulo");
        }

        Chofer chofer = choferRepository.findById(servicioDTO.getIdChofer())
                .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + servicioDTO.getIdChofer()));

        Empresa empresa = empresaRepository.findById(servicioDTO.getIdEmpresa())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + servicioDTO.getIdEmpresa()));

        try {
            Servicio servicio = servicioMapper.toEntity(servicioDTO);
            servicio.setChofer(chofer);
            servicio.setEmpresa(empresa);

            Servicio guardado = servicioRepository.save(servicio);
            return servicioMapper.toDTO(guardado);

        } catch (Exception e) {
            throw new RuntimeException("Error al crear servicio: " + e.getMessage(), e);
        }

    }

    @Override
    public ServicioDTO update(Long id, ServicioDTO servicioDTO) throws ServiceException {
        if (id == null || servicioDTO == null) {
            throw new IllegalArgumentException("El ID y el servicio no pueden ser nulos");
        }

        Servicio existente = servicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con ID: " + id));

        try {
            if (servicioDTO.getIdChofer() != null) {
                Chofer chofer = choferRepository.findById(servicioDTO.getIdChofer())
                        .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + servicioDTO.getIdChofer()));
                existente.setChofer(chofer);
            }

            if (servicioDTO.getIdEmpresa() != null) {
                Empresa empresa = empresaRepository.findById(servicioDTO.getIdEmpresa())
                        .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + servicioDTO.getIdEmpresa()));
                existente.setEmpresa(empresa);
            }

            // Actualiza otros campos del servicio

            Servicio actualizado = servicioRepository.save(existente);
            return servicioMapper.toDTO(actualizado);

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar servicio: " + e.getMessage(), e);
        }

    }

    @Override
    public ServicioDTO findById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        Servicio existente = servicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con ID: " + id));

        try {
            return servicioMapper.toDTO(existente);
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar servicio: " + e.getMessage(), e);
        }

    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        Servicio existente = servicioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio no encontrado con ID: " + id));

        try {
            servicioRepository.delete(existente);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar servicio: " + e.getMessage(), e);
        }


    }

    @Override
    public List<ServicioDTO> findAll() throws ServiceException {
        List<Servicio> servicios = servicioRepository.findAll();

        if (servicios.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron servicios registrados");
        }

        return servicios.stream()
                .map(servicioMapper::toDTO)
                .toList();

    }
}
