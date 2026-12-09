package es.stoa.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tipo_activo")
public class TipoActivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Familia familia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id")
    private Sector sector;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Familia getFamilia() {
        return familia;
    }

    public Sector getSector() {
        return sector;
    }

    protected TipoActivo() { }
}