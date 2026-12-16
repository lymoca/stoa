package es.stoa.backend.dto;

import java.time.LocalDateTime;

public record RecursoDTO(
        Long id,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        int capacidad,
        int disponibles
) { }
