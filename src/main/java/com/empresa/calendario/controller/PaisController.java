package com.empresa.calendario.controller;

import com.empresa.calendario.dto.PaisDTO;
import com.empresa.calendario.entity.Pais;
import com.empresa.calendario.repository.PaisRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/paises")
@Tag(name = "Países", description = "Gestión de países")
@CrossOrigin(origins = "*")
public class PaisController {
    
    private final PaisRepository paisRepository;

    public PaisController(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }
    
    @GetMapping
    @Operation(summary = "Listar todos los países activos")
    public ResponseEntity<List<PaisDTO>> listarPaises() {
        List<PaisDTO> paises = paisRepository.findByActivoTrue().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(paises);
    }
    
    @GetMapping("/{codigo}")
    @Operation(summary = "Obtener país por código")
    public ResponseEntity<PaisDTO> obtenerPorCodigo(@PathVariable String codigo) {
        return paisRepository.findByCodigo(codigo)
                .map(this::convertirADTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    private PaisDTO convertirADTO(Pais pais) {
        return PaisDTO.builder()
                .id(pais.getId())
                .nombre(pais.getNombre())
                .codigo(pais.getCodigo())
                .activo(pais.getActivo())
                .build();
    }
}