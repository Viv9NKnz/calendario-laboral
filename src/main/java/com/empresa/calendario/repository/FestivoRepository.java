package com.empresa.calendario.repository;

import com.empresa.calendario.entity.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FestivoRepository extends JpaRepository<Festivo, Long> {

    @Query("SELECT f FROM Festivo f WHERE f.pais.id = :paisId AND f.activo = true")
    List<Festivo> findByPaisIdAndActivoTrue(@Param("paisId") Long paisId);

    @Query("SELECT f FROM Festivo f WHERE f.pais.codigo = :codigoPais AND f.activo = true")
    List<Festivo> findByPaisCodigoAndActivoTrue(@Param("codigoPais") String codigoPais);

    @Query("SELECT f FROM Festivo f WHERE f.esFechaFija = true AND f.mes = :mes AND f.dia = :dia AND f.pais.id = :paisId")
    List<Festivo> findFestivosFijosByFechaAndPais(
        @Param("mes") Integer mes,
        @Param("dia") Integer dia,
        @Param("paisId") Long paisId
    );
}
