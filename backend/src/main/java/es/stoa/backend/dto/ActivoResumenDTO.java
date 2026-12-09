package es.stoa.backend.dto;

import es.stoa.backend.model.Familia;
import java.math.BigDecimal;

public record ActivoResumenDTO(
        Long id,
        String titulo,
        String tipo,
        Familia familia,
        String organizacion,
        String ciudad,
        String sector,
        String imagenUrl,
        String imagenCredito,
        boolean gratuito,
        BigDecimal precioOrientativo,
        AccesibilidadDTO accesibilidad
) { }