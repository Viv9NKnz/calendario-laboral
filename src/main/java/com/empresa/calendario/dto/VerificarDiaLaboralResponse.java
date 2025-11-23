package com.empresa.calendario.dto;

import java.time.LocalDate;

public class VerificarDiaLaboralResponse {
    private LocalDate fecha;
    private String diaSemana;
    private Boolean esDiaLaboral;
    private Boolean esFestivo;
    private String nombreFestivo;
    
}