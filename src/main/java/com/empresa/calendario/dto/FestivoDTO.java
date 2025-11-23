package com.empresa.calendario.dto;
import jakarta.validation.constraints.*;


public class FestivoDTO {
    private Long id;
    
    @NotNull(message = "El ID de país es obligatorio")
    private Long paisId;
    
    private String codigoPais;
    private String nombrePais;
    
    @NotBlank(message = "El nombre del festivo es obligatorio")
    @Size(max = 200, message = "El nombre no debe exceder 200 caracteres")
    private String nombre;
    
    @Min(value = 1, message = "El día debe estar entre 1 y 31")
    @Max(value = 31, message = "El día debe estar entre 1 y 31")
    private Integer dia;
    
    @Min(value = 1, message = "El mes debe estar entre 1 y 12")
    @Max(value = 12, message = "El mes debe estar entre 1 y 12")
    private Integer mes;
    
    private Integer diasPascua;
    
    @NotNull(message = "El tipo de festivo es obligatorio")
    private Long tipoFestivoId;
    
    private String tipoFestivoNombre;
    
    @NotNull(message = "Debe especificar si es fecha fija")
    private Boolean esFechaFija;
    
    private String observaciones;
    private Boolean activo;
}