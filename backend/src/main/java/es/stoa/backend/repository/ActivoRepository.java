package es.stoa.backend.repository;

import es.stoa.backend.model.Activo;
import es.stoa.backend.model.Familia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ActivoRepository extends JpaRepository<Activo, Long> {

    @Query(value = """
            select a from Activo a
            join fetch a.tipoActivo t
            join fetch a.organizacion o
            join fetch o.sector s
            where (:texto is null
                   or lower(a.titulo) like lower(concat('%', :texto, '%'))
                   or lower(a.descripcion) like lower(concat('%', :texto, '%')))
              and (:sector is null or s.id = :sector)
              and (:familia is null or t.familia = :familia)
              and (:gratuito is null or a.gratuito = :gratuito)
              and (:sinEscalones is null or a.accesoSinEscalones = :sinEscalones)
              and (:aseos is null or a.aseosAdaptados = :aseos)
              and (:bucle is null or a.bucleMagnetico = :bucle)
              and (:lenguaSignos is null or a.lenguaSignos = :lenguaSignos)
              and (:subtitulado is null or a.subtitulado = :subtitulado)
              and (:sesionTranquila is null or a.sesionTranquila = :sesionTranquila)
              and (:lecturaFacil is null or a.lecturaFacil = :lecturaFacil)
            order by a.titulo
            """,
            countQuery = """
            select count(a) from Activo a
            join a.tipoActivo t
            join a.organizacion o
            join o.sector s
            where (:texto is null
                   or lower(a.titulo) like lower(concat('%', :texto, '%'))
                   or lower(a.descripcion) like lower(concat('%', :texto, '%')))
              and (:sector is null or s.id = :sector)
              and (:familia is null or t.familia = :familia)
              and (:gratuito is null or a.gratuito = :gratuito)
              and (:sinEscalones is null or a.accesoSinEscalones = :sinEscalones)
              and (:aseos is null or a.aseosAdaptados = :aseos)
              and (:bucle is null or a.bucleMagnetico = :bucle)
              and (:lenguaSignos is null or a.lenguaSignos = :lenguaSignos)
              and (:subtitulado is null or a.subtitulado = :subtitulado)
              and (:sesionTranquila is null or a.sesionTranquila = :sesionTranquila)
              and (:lecturaFacil is null or a.lecturaFacil = :lecturaFacil)
            """)
    Page<Activo> buscar(
            @Param("texto") String texto,
            @Param("sector") Long sector,
            @Param("familia") Familia familia,
            @Param("gratuito") Boolean gratuito,
            @Param("sinEscalones") Boolean sinEscalones,
            @Param("aseos") Boolean aseos,
            @Param("bucle") Boolean bucle,
            @Param("lenguaSignos") Boolean lenguaSignos,
            @Param("subtitulado") Boolean subtitulado,
            @Param("sesionTranquila") Boolean sesionTranquila,
            @Param("lecturaFacil") Boolean lecturaFacil,
            Pageable pageable);
    @Query("""
            select a from Activo a
            join fetch a.tipoActivo
            join fetch a.organizacion o
            join fetch o.sector
            where a.id = :id
            """)
    Optional<Activo> findFichaById(@Param("id") Long id);
}