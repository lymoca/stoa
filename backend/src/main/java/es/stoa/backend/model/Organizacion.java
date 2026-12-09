package es.stoa.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "organizacion")
public class Organizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getWeb() {
        return web;
    }

    public Sector getSector() {
        return sector;
    }

    @Column(length = 80)
    private String ciudad;

    @Column(length = 255)
    private String web;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id")
    private Sector sector;

    protected Organizacion() { }
}