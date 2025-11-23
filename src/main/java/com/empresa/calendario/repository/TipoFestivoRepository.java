package com.empresa.calendario.repository;

import com.empresa.calendario.entity.TipoFestivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TipoFestivoRepository extends JpaRepository<TipoFestivo, Long> {
    Optional<TipoFestivo> findByTipo(String tipo);
    List<TipoFestivo> findByActivoTrue();
}

