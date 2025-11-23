package com.empresa.calendario.dto;

import java.util.List;

public class ResumenCalendarioDTO {


    private Integer anio;
    private String codigoPais;
    private String nombrePais;
    private String tipoCalendario;
    private Long totalDias;
    private Long diasLaborales;
    private Long diasFestivos;
    private Long diasFinSemana;
    private List<DiasLaboralesDTO> resumenMensual;
}