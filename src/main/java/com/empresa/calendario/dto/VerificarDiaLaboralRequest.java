package com.empresa.calendario.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerificarDiaLaboralRequest {

    @NotNull(message = "La fecha es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @NotBlank(message = "El código de país es obligatorio")
    private String codigoPais;

    private String tipoCalendario = "Laboral";

    public java.time.LocalDate getFecha() {
        return this.fecha;
    }

    public String getCodigoPais() {
        return this.codigoPais;
    }

    public String getTipoCalendario() {
        return this.tipoCalendario;
    }
}