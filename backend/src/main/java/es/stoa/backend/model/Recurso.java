package es.stoa.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recurso")
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "activo_id")
    private Activo activo;

    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private int capacidad;
    private int disponibles;

    public Long getId() {
        return id;
    }

    public Activo getActivo() {
        return activo;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getDisponibles() {
        return disponibles;
    }

    protected Recurso() { }
}