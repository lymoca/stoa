package es.stoa.backend.dto;

import es.stoa.backend.model.Activo;

public record AccesibilidadDTO(
        boolean accesoSinEscalones,
        boolean aseosAdaptados,
        boolean bucleMagnetico,
        boolean lenguaSignos,
        boolean subtitulado,
        boolean sesionTranquila,
        boolean lecturaFacil
) {
    public static AccesibilidadDTO de(Activo a) {
        return new AccesibilidadDTO(
                a.isAccesoSinEscalones(),
                a.isAseosAdaptados(),
                a.isBucleMagnetico(),
                a.isLenguaSignos(),
                a.isSubtitulado(),
                a.isSesionTranquila(),
                a.isLecturaFacil());
    }
}