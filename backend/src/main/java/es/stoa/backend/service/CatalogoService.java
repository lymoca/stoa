package es.stoa.backend.service;

import es.stoa.backend.dto.AccesibilidadDTO;
import es.stoa.backend.dto.ActivoResumenDTO;
import es.stoa.backend.model.Activo;
import es.stoa.backend.repository.ActivoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import es.stoa.backend.dto.FiltroCatalogo;
import es.stoa.backend.dto.PaginaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class CatalogoService {

    private final ActivoRepository activoRepository;

    public CatalogoService(ActivoRepository activoRepository) {
        this.activoRepository = activoRepository;
    }

    @Transactional(readOnly = true)
    public PaginaDTO<ActivoResumenDTO> buscar(FiltroCatalogo f, int pagina, int tamano) {
        Pageable pageable = PageRequest.of(
                Math.max(pagina, 0),
                Math.min(Math.max(tamano, 1), 50));

        Page<Activo> resultado = activoRepository.buscar(
                f.texto(), f.sector(), f.familia(), f.gratuito(),
                f.sinEscalones(), f.aseos(), f.bucle(), f.lenguaSignos(),
                f.subtitulado(), f.sesionTranquila(), f.lecturaFacil(),
                pageable);

        return PaginaDTO.de(resultado.map(this::aDTO));
    }

    private ActivoResumenDTO aDTO(Activo a) {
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
                AccesibilidadDTO.de(a));
    }
}