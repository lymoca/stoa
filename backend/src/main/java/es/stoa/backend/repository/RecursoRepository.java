package es.stoa.backend.repository;

import es.stoa.backend.model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RecursoRepository extends JpaRepository<Recurso, Long> {

    @Query("""
            select r from Recurso r
            where r.activo.id = :activoId
              and r.fechaFin >= :desde
            order by r.fechaInicio
            """)
    List<Recurso> findProximas(@Param("activoId") Long activoId,
                               @Param("desde") LocalDateTime desde);
}
