package es.stoa.backend.dto;

import es.stoa.backend.model.Familia;

public record FiltroCatalogo(
        String texto,
        Long sector,
        Familia familia,
        Boolean gratuito,
        Boolean sinEscalones,
        Boolean aseos,
        Boolean bucle,
        Boolean lenguaSignos,
        Boolean subtitulado,
        Boolean sesionTranquila,
        Boolean lecturaFacil
) { }