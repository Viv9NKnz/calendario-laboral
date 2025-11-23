package com.empresa.calendario.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.empresa.calendario.dto.CalendarioDTO;
import com.empresa.calendario.dto.VerificarDiaLaboralResponse;
import com.empresa.calendario.dto.ResumenCalendarioDTO;

@Service
public class CalendarioService {

    public List<CalendarioDTO> generarCalendarioAnual(Integer anio, String codigoPais, String tipoCalendario) {
        throw new UnsupportedOperationException("Unimplemented method 'generarCalendarioAnual'");
    }

    public List<CalendarioDTO> obtenerCalendarioPorRango(LocalDate fechaInicio, LocalDate fechaFin, String codigoPais, String tipoCalendario) {
        throw new UnsupportedOperationException("Unimplemented method 'obtenerCalendarioPorRango'");
    }

    public List<CalendarioDTO> obtenerFestivosDelAnio(Integer anio, String codigoPais) {
        throw new UnsupportedOperationException("Unimplemented method 'obtenerFestivosDelAnio'");
    }

    public VerificarDiaLaboralResponse verificarDiaLaboral(LocalDate fecha, String codigoPais, String tipoCalendario) {
        throw new UnsupportedOperationException("Unimplemented method 'verificarDiaLaboral'");
    }

    public ResumenCalendarioDTO obtenerResumenAnual(Integer anio, String codigoPais, String tipoCalendario) {
        throw new UnsupportedOperationException("Unimplemented method 'obtenerResumenAnual'");
    }
}
