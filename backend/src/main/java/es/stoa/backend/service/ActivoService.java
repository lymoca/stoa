package es.stoa.backend.service;

import es.stoa.backend.dto.*;
import es.stoa.backend.model.Activo;
import es.stoa.backend.repository.ActivoRepository;
import es.stoa.backend.repository.RecursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivoService {

    private final ActivoRepository activoRepository;
    private final RecursoRepository recursoRepository;

    public ActivoService(ActivoRepository activoRepository,
                         RecursoRepository recursoRepository) {
        this.activoRepository = activoRepository;
        this.recursoRepository = recursoRepository;
    }

    @Transactional(readOnly = true)
    public ActivoFichaDTO ficha(Long id) {
        Activo a = activoRepository.findFichaById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Activo no encontrado"));

        List<RecursoDTO> sesiones = recursoRepository
                .findProximas(id, LocalDateTime.now()).stream()
                .map(r -> new RecursoDTO(
                        r.getId(),
                        r.getFechaInicio(),
                        r.getFechaFin(),
                        r.getCapacidad(),
                        r.getDisponibles()))
                .toList();

        return new ActivoFichaDTO(
                a.getId(),
                a.getTitulo(),
                a.getDescripcion(),
                a.getTipoActivo().getNombre(),
                a.getTipoActivo().getFamilia(),
                a.getOrganizacion().getNombre(),
                a.getOrganizacion().getCiudad(),
                a.getOrganizacion().getWeb(),
                a.getOrganizacion().getSector().getNombre(),
                a.getImagenUrl(),
                a.getImagenCredito(),
                a.getEnlaceUrl(),
                a.isGratuito(),
                a.getPrecioOrientativo(),
                AccesibilidadDTO.de(a),
                sesiones);
    }
}