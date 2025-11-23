package com.empresa.calendario.controller;

import com.empresa.calendario.dto.*;
import com.empresa.calendario.service.CalendarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/calendario")
@Tag(name = "Calendario", description = "Endpoints para gestión de calendarios laborales")
@CrossOrigin(origins = "*")
public class CalendarioController {

    private final CalendarioService calendarioService;

    public CalendarioController(CalendarioService calendarioService) {
        this.calendarioService = calendarioService;
    }

    // The @RequiredArgsConstructor from Lombok will generate a constructor for final fields,
    // so Spring will inject CalendarioService automatically.
    
    @PostMapping("/generar")
    @Operation(summary = "Generar calendario anual", 
               description = "Genera el calendario completo para un año, país y tipo específico")
    public ResponseEntity<List<CalendarioDTO>> generarCalendario(
            @RequestParam Integer anio,
            @RequestParam String codigoPais,
            @RequestParam(defaultValue = "Laboral") String tipoCalendario) {
        
        List<CalendarioDTO> calendario = calendarioService.generarCalendarioAnual(anio, codigoPais, tipoCalendario);
        return ResponseEntity.status(HttpStatus.CREATED).body(calendario);
    }
    
    @GetMapping("/rango")
    @Operation(summary = "Obtener calendario por rango de fechas")
    public ResponseEntity<List<CalendarioDTO>> obtenerPorRango(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam String codigoPais,
            @RequestParam(defaultValue = "Laboral") String tipoCalendario) {
        
        List<CalendarioDTO> calendario = calendarioService.obtenerCalendarioPorRango(
                fechaInicio, fechaFin, codigoPais, tipoCalendario);
        return ResponseEntity.ok(calendario);
    }
    
    @GetMapping("/festivos/{anio}")
    @Operation(summary = "Obtener festivos de un año")
    public ResponseEntity<List<CalendarioDTO>> obtenerFestivos(
            @PathVariable Integer anio,
            @RequestParam String codigoPais) {
        
        List<CalendarioDTO> festivos = calendarioService.obtenerFestivosDelAnio(anio, codigoPais);
        return ResponseEntity.ok(festivos);
    }
    
    @PostMapping("/verificar-dia-laboral")
    @Operation(summary = "Verificar si una fecha es día laboral")
    public ResponseEntity<VerificarDiaLaboralResponse> verificarDiaLaboral(
            @Valid @RequestBody VerificarDiaLaboralRequest request) {
        
        VerificarDiaLaboralResponse response = calendarioService.verificarDiaLaboral(
                request.getFecha(), request.getCodigoPais(), request.getTipoCalendario());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/verificar-dia-laboral")
    @Operation(summary = "Verificar si una fecha es día laboral (GET)")
    public ResponseEntity<VerificarDiaLaboralResponse> verificarDiaLaboralGet(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam String codigoPais,
            @RequestParam(defaultValue = "Laboral") String tipoCalendario) {
        
        VerificarDiaLaboralResponse response = calendarioService.verificarDiaLaboral(
                fecha, codigoPais, tipoCalendario);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/resumen/{anio}")
    @Operation(summary = "Obtener resumen anual de días laborales")
    public ResponseEntity<ResumenCalendarioDTO> obtenerResumen(
            @PathVariable Integer anio,
            @RequestParam String codigoPais,
            @RequestParam(defaultValue = "Laboral") String tipoCalendario) {
        
        ResumenCalendarioDTO resumen = calendarioService.obtenerResumenAnual(anio, codigoPais, tipoCalendario);
        return ResponseEntity.ok(resumen);
    }
}