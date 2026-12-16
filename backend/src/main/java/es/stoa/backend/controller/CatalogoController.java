package es.stoa.backend.controller;

import es.stoa.backend.dto.ActivoResumenDTO;
import es.stoa.backend.dto.FiltroCatalogo;
import es.stoa.backend.dto.PaginaDTO;
import es.stoa.backend.service.CatalogoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/catalogo")
public class CatalogoController {

    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @GetMapping
    public PaginaDTO<ActivoResumenDTO> buscar(
            FiltroCatalogo filtro,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "12") int tamano) {
        return catalogoService.buscar(filtro, pagina, tamano);
    }
}