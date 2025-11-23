package com.empresa.calendario.dto;

import jakarta.validation.constraints.*;

public class PaisDTO {
    private Long id;

    @NotBlank(message = "El nombre del país es obligatorio")
    @Size(max = 100, message = "El nombre no debe exceder 100 caracteres")
    private String nombre;

    @NotBlank(message = "El código del país es obligatorio")
    @Size(min = 3, max = 3, message = "El código debe tener 3 caracteres")
    private String codigo;

    private Boolean activo;

    public PaisDTO() {}

    public PaisDTO(Long id, String nombre, String codigo, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    // Manual builder to avoid relying on Lombok builder generation
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String nombre;
        private String codigo;
        private Boolean activo;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder codigo(String codigo) {
            this.codigo = codigo;
            return this;
        }

        public Builder activo(Boolean activo) {
            this.activo = activo;
            return this;
        }

        public PaisDTO build() {
            return new PaisDTO(id, nombre, codigo, activo);
        }
    }
}


