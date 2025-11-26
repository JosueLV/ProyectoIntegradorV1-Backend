package com.example.ProyectoIntegrador.controller.general;

import com.example.ProyectoIntegrador.dto.ChoferDTO;
import com.example.ProyectoIntegrador.service.service.ChoferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/choferes")
public class ChoferController {

    private final ChoferService choferService;

    public ChoferController(ChoferService choferService) {
        this.choferService = choferService;
    }
    @GetMapping
    public ResponseEntity<List<ChoferDTO>> listAll() {
        List<ChoferDTO> choferes = choferService.findAll();
        return ResponseEntity.ok(choferes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChoferDTO> read(@PathVariable Long id) {
        ChoferDTO chofer = choferService.findById(id);
        return ResponseEntity.ok(chofer);
    }

    @PostMapping
    public ResponseEntity<ChoferDTO> create(@RequestBody ChoferDTO choferDTO) {
        ChoferDTO creado = choferService.create(choferDTO);
        return ResponseEntity.ok(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChoferDTO> update(@PathVariable Long id, @RequestBody ChoferDTO choferDTO) {
        ChoferDTO actualizado = choferService.update(id, choferDTO);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        choferService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
