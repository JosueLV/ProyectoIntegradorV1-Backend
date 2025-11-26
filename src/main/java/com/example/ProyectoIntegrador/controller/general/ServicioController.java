package com.example.ProyectoIntegrador.controller.general;

import com.example.ProyectoIntegrador.dto.ServicioDTO;
import com.example.ProyectoIntegrador.service.service.ServicioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/servicios")
public class ServicioController {
    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }
    @GetMapping
    public ResponseEntity<List<ServicioDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(servicioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioDTO> read(@PathVariable Long id) throws ServiceException {
        ServicioDTO servicioDTO = servicioService.findById(id);
        return ResponseEntity.ok(servicioDTO);
    }

    @PostMapping
    public ResponseEntity<ServicioDTO> create(@RequestBody ServicioDTO servicioDTO) throws Exception {
        ServicioDTO servicioCreado = servicioService.create(servicioDTO);
        return new ResponseEntity<>(servicioCreado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioDTO> update(@PathVariable Long id, @RequestBody ServicioDTO servicioDTO) throws ServiceException {
        ServicioDTO servicioActualizado = servicioService.update(id, servicioDTO);
        return ResponseEntity.ok(servicioActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        servicioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
