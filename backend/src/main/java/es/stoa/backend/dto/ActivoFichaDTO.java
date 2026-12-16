package es.stoa.backend.dto;

import es.stoa.backend.model.Familia;

import java.math.BigDecimal;
import java.util.List;

public record ActivoFichaDTO(
        Long id,
        String titulo,
        String descripcion,
        String tipo,
        Familia familia,
        String organizacion,
        String ciudad,
        String web,
        String sector,
        String imagenUrl,
        String imagenCredito,
        String enlaceUrl,
        boolean gratuito,
        BigDecimal precioOrientativo,
        AccesibilidadDTO accesibilidad,
        List<RecursoDTO> sesiones
) { }