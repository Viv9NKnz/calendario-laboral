package com.empresa.calendario.repository;

import com.empresa.calendario.entity.TipoCalendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TipoCalendarioRepository extends JpaRepository<TipoCalendario, Long> {
    Optional<TipoCalendario> findByTipo(String tipo);
    List<TipoCalendario> findByActivoTrue();
}

