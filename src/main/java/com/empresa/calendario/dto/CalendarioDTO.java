package com.empresa.calendario.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalendarioDTO {
    private Long id;
    
    @NotNull(message = "La fecha es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;
    
    private String diaSemana;
    private Integer anio;
    private Integer mes;
    private Integer dia;
    
    @NotBlank(message = "El código de país es obligatorio")
    private String codigoPais;
    
    private String nombrePais;
    
    @NotBlank(message = "El tipo de calendario es obligatorio")
    private String tipoCalendario;
    
    private Boolean esFestivo;
    private Boolean esDiaLaboral;
    private String nombreFestivo;
    private String tipoFestivo;
    private String descripcion;
    private String observaciones;
}
