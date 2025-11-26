package com.example.ProyectoIntegrador.service.impl;

import com.example.ProyectoIntegrador.controller.exceptions.ResourceNotFoundException;
import com.example.ProyectoIntegrador.dto.EmpresaDTO;
import com.example.ProyectoIntegrador.entity.Empresa;
import com.example.ProyectoIntegrador.mappers.EmpresaMapper;
import com.example.ProyectoIntegrador.repository.EmpresaRepository;
import com.example.ProyectoIntegrador.service.service.EmpresaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmpresaServiceImpl implements EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final EmpresaMapper empresaMapper;

    public EmpresaServiceImpl(EmpresaRepository empresaRepository, EmpresaMapper empresaMapper) {
        this.empresaRepository = empresaRepository;
        this.empresaMapper = empresaMapper;
    }

    @Override
    public EmpresaDTO create(EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresa = empresaMapper.toEntity(empresaDTO);
            Empresa empresaSaved = empresaRepository.save(empresa);
            return empresaMapper.toDTO(empresaSaved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Empresa", e);
        }

    }

    @Override
    public EmpresaDTO update(Long id, EmpresaDTO empresaDTO) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + id));

            empresa.setNombre(empresaDTO.getNombre());
            empresa.setDireccion(empresaDTO.getDireccion());
            empresa.setTelefono(empresaDTO.getTelefono());


            Empresa empresaActualizada = empresaRepository.save(empresa);
            return empresaMapper.toDTO(empresaActualizada);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Empresa", e);
        }


    }

    @Override
    public EmpresaDTO findById(Long id) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + id));

            return empresaMapper.toDTO(empresa);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer la Empresa con ID " + id, e);
        }

    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!empresaRepository.existsById(id)) {
                throw new ResourceNotFoundException("Empresa no encontrada con ID: " + id);
            }

            empresaRepository.deleteById(id);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la Empresa con ID " + id, e);
        }


    }

    @Override
    public List<EmpresaDTO> findAll() throws ServiceException {
        try {
            List<Empresa> empresas = empresaRepository.findAll();
            return empresaMapper.toDTOs(empresas);
        } catch (Exception e) {
            throw new ServiceException("Error al listar las empresas", e);
        }

    }
}
