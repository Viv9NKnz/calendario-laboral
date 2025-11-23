package com.empresa.calendario.repository;

import com.empresa.calendario.entity.Calendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalendarioRepository extends JpaRepository<Calendario, Long> {

    @Query("SELECT c FROM Calendario c WHERE c.fecha = :fecha AND c.pais.codigo = :codigoPais AND c.tipoCalendario.tipo = :tipoCalendario")
    Optional<Calendario> findByFechaAndPaisCodigoAndTipoCalendarioTipo(
        @Param("fecha") LocalDate fecha,
        @Param("codigoPais") String codigoPais,
        @Param("tipoCalendario") String tipoCalendario
    );

    @Query("SELECT c FROM Calendario c WHERE c.fecha BETWEEN :fechaInicio AND :fechaFin AND c.pais.codigo = :codigoPais AND c.tipoCalendario.tipo = :tipoCalendario ORDER BY c.fecha")
    List<Calendario> findByRangoFechasAndPaisAndTipo(
        @Param("fechaInicio") LocalDate fechaInicio,
        @Param("fechaFin") LocalDate fechaFin,
        @Param("codigoPais") String codigoPais,
        @Param("tipoCalendario") String tipoCalendario
    );

    @Query("SELECT c FROM Calendario c WHERE EXTRACT(YEAR FROM c.fecha) = :anio AND c.pais.codigo = :codigoPais AND c.tipoCalendario.tipo = :tipoCalendario ORDER BY c.fecha")
    List<Calendario> findByAnioAndPaisAndTipo(
        @Param("anio") Integer anio,
        @Param("codigoPais") String codigoPais,
        @Param("tipoCalendario") String tipoCalendario
    );

    @Query("SELECT c FROM Calendario c WHERE c.esFestivo = true AND EXTRACT(YEAR FROM c.fecha) = :anio AND c.pais.codigo = :codigoPais ORDER BY c.fecha")
    List<Calendario> findFestivosByAnioAndPais(
        @Param("anio") Integer anio,
        @Param("codigoPais") String codigoPais
    );

    @Query("SELECT COUNT(c) FROM Calendario c WHERE EXTRACT(MONTH FROM c.fecha) = :mes AND EXTRACT(YEAR FROM c.fecha) = :anio AND c.esDiaLaboral = true AND c.pais.codigo = :codigoPais")
    Long countDiasLaboralesByMesAndAnioAndPais(
        @Param("mes") Integer mes,
        @Param("anio") Integer anio,
        @Param("codigoPais") String codigoPais
    );
}
