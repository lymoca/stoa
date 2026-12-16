package es.stoa.backend.controller;

import es.stoa.backend.dto.ActivoFichaDTO;
import es.stoa.backend.service.ActivoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activos")
public class ActivoController {

    private final ActivoService activoService;

    public ActivoController(ActivoService activoService) {
        this.activoService = activoService;
    }

    @GetMapping("/{id}")
    public ActivoFichaDTO ficha(@PathVariable Long id) {
        return activoService.ficha(id);
    }
}