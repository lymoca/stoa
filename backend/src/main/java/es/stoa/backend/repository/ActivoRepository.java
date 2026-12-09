package es.stoa.backend.repository;

import es.stoa.backend.model.Activo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ActivoRepository extends JpaRepository<Activo, Long> {

    @Query("""
            select a from Activo a
            join fetch a.tipoActivo
            join fetch a.organizacion o
            join fetch o.sector
            order by a.titulo
            """)
    List<Activo> findCatalogo();
}