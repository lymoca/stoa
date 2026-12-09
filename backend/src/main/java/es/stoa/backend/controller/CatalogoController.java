package es.stoa.backend.controller;

import es.stoa.backend.dto.ActivoResumenDTO;
import es.stoa.backend.service.CatalogoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public List<ActivoResumenDTO> listar() {
        return catalogoService.listar();
    }
}