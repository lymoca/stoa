package es.stoa.backend.service;

import es.stoa.backend.dto.AccesibilidadDTO;
import es.stoa.backend.dto.ActivoResumenDTO;
import es.stoa.backend.model.Activo;
import es.stoa.backend.repository.ActivoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CatalogoService {

    private final ActivoRepository activoRepository;

    public CatalogoService(ActivoRepository activoRepository) {
        this.activoRepository = activoRepository;
    }

    @Transactional(readOnly = true)
    public List<ActivoResumenDTO> listar() {
        return activoRepository.findCatalogo().stream()
                .map(this::aDto)
                .toList();
    }

    private ActivoResumenDTO aDto(Activo a) {
        return new ActivoResumenDTO(
                a.getId(),
                a.getTitulo(),
                a.getTipoActivo().getNombre(),
                a.getTipoActivo().getFamilia(),
                a.getOrganizacion().getNombre(),
                a.getOrganizacion().getCiudad(),
                a.getOrganizacion().getSector().getNombre(),
                a.getImagenUrl(),
                a.getImagenCredito(),
                a.isGratuito(),
                a.getPrecioOrientativo(),
                new AccesibilidadDTO(
                        a.isAccesoSinEscalones(),
                        a.isAseosAdaptados(),
                        a.isBucleMagnetico(),
                        a.isLenguaSignos(),
                        a.isSubtitulado(),
                        a.isSesionTranquila(),
                        a.isLecturaFacil()));
    }
}