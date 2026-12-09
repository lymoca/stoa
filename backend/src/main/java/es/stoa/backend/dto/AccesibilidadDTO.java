package es.stoa.backend.dto;

public record AccesibilidadDTO(
        boolean accesoSinEscalones,
        boolean aseosAdaptados,
        boolean bucleMagnetico,
        boolean lenguaSignos,
        boolean subtitulado,
        boolean sesionTranquila,
        boolean lecturaFacil
) { }