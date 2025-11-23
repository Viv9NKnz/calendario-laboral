package com.empresa.calendario.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tipofestivo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SuppressWarnings("unused")
public class Festivo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String tipo;
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    // Fixed-date fields (month/day) and flag
    @Column
    private Integer mes;

    @Column
    private Integer dia;

    @Column(nullable = false)
    @Builder.Default
    private Boolean esFechaFija = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pais_id", nullable = false)
    private Pais pais;

    @Column(nullable = false)
    @Builder.Default
    private Boolean activo = true;
    
    @Column(name = "fechacreacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;
    
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
   }
}
