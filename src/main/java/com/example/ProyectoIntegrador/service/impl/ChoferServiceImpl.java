package com.example.ProyectoIntegrador.service.impl;

import com.example.ProyectoIntegrador.controller.exceptions.ResourceNotFoundException;
import com.example.ProyectoIntegrador.dto.ChoferDTO;
import com.example.ProyectoIntegrador.dto.ServicioDTO;
import com.example.ProyectoIntegrador.entity.Chofer;
import com.example.ProyectoIntegrador.entity.Empresa;
import com.example.ProyectoIntegrador.entity.Servicio;
import com.example.ProyectoIntegrador.mappers.ChoferMapper;
import com.example.ProyectoIntegrador.repository.ChoferRepository;
import com.example.ProyectoIntegrador.repository.EmpresaRepository;
import com.example.ProyectoIntegrador.repository.ServicioRepository;
import com.example.ProyectoIntegrador.service.service.ChoferService;
import jakarta.transaction.Transactional;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ChoferServiceImpl implements ChoferService {
    private final ChoferRepository choferRepository;
    private final ChoferMapper choferMapper;
    private final EmpresaRepository empresaRepository;

    public ChoferServiceImpl(ChoferRepository choferRepository, ChoferMapper choferMapper, ServicioRepository servicioRepository, EmpresaRepository empresaRepository) {
        this.choferRepository = choferRepository;
        this.choferMapper = choferMapper;
        this.empresaRepository = empresaRepository;
    }
    @Transactional
    @Override
    public ChoferDTO create(ChoferDTO choferDTO) throws ServiceException {
        if (choferDTO == null) {
            throw new IllegalArgumentException("El chofer no puede ser nulo");
        }

        Chofer chofer = new Chofer();
        chofer.setNombre(choferDTO.getNombre());

// Si el DTO incluye servicios, procesarlos
        if (choferDTO.getServicios() != null && !choferDTO.getServicios().isEmpty()) {
            List<Servicio> servicios = new ArrayList<>();
            for (ServicioDTO s : choferDTO.getServicios()) {
                Empresa empresa = empresaRepository.findById(s.getIdEmpresa())
                        .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + s.getIdEmpresa()));

                Servicio servicio = new Servicio();
                servicio.setChofer(chofer);
                servicio.setEmpresa(empresa);
                servicio.setFecha_llegada(s.getFecha_llegada());
                servicio.setEstado(s.getEstado());

                servicios.add(servicio);
            }
            chofer.setServicios(servicios);
        }

        Chofer guardado = choferRepository.save(chofer);
        return choferMapper.toDTO(guardado);


    }
    @Transactional
    @Override
    public ChoferDTO update(Long id, ChoferDTO choferDTO) throws ServiceException {
        if (id == null || choferDTO == null) {
            throw new IllegalArgumentException("El ID y el chofer no pueden ser nulos");
        }

        Chofer choferExistente = choferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + id));

        choferExistente.setNombre(choferDTO.getNombre());

// Si el DTO incluye servicios, actualizarlos
        if (choferDTO.getServicios() != null && !choferDTO.getServicios().isEmpty()) {
            choferExistente.getServicios().clear();
            List<Servicio> nuevosServicios = new ArrayList<>();

            for (ServicioDTO s : choferDTO.getServicios()) {
                Empresa empresa = empresaRepository.findById(s.getIdEmpresa())
                        .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + s.getIdEmpresa()));

                Servicio servicio = new Servicio();
                servicio.setChofer(choferExistente);
                servicio.setEmpresa(empresa);
                servicio.setFecha_llegada(s.getFecha_llegada());
                servicio.setEstado(s.getEstado());

                nuevosServicios.add(servicio);
            }
            choferExistente.setServicios(nuevosServicios);
        }

        Chofer actualizado = choferRepository.save(choferExistente);
        return choferMapper.toDTO(actualizado);

    }
    @Transactional
    @Override
    public ChoferDTO findById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        Chofer chofer = choferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chofer no encontrado con ID: " + id));

        return choferMapper.toDTO(chofer);

    }
    @Transactional
    @Override
    public void deleteById(Long id) throws ServiceException {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        if (!choferRepository.existsById(id)) {
            throw new ResourceNotFoundException("Chofer no encontrado con ID: " + id);
        }

        try {
            choferRepository.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("No se puede eliminar el chofer porque tiene servicios asociados", ex);
        }



    }
    @Transactional
    @Override
    public List<ChoferDTO> findAll() throws ServiceException {
        List<Chofer> choferes = choferRepository.findAll();
        return choferes.stream()
                .map(choferMapper::toDTO)
                .toList();

    }
}
