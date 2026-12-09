package es.stoa.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;



@Entity
@Table(name = "activo")
public class Activo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public TipoActivo getTipoActivo() {
        return tipoActivo;
    }

    public Organizacion getOrganizacion() {
        return organizacion;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public String getImagenCredito() {
        return imagenCredito;
    }

    public String getEnlaceUrl() {
        return enlaceUrl;
    }

    public BigDecimal getPrecioOrientativo() {
        return precioOrientativo;
    }

    public boolean isGratuito() {
        return gratuito;
    }

    public boolean isAccesoSinEscalones() {
        return accesoSinEscalones;
    }

    public boolean isAseosAdaptados() {
        return aseosAdaptados;
    }

    public boolean isBucleMagnetico() {
        return bucleMagnetico;
    }

    public boolean isLenguaSignos() {
        return lenguaSignos;
    }

    public boolean isSubtitulado() {
        return subtitulado;
    }

    public boolean isSesionTranquila() {
        return sesionTranquila;
    }

    public boolean isLecturaFacil() {
        return lecturaFacil;
    }

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_activo_id")
    private TipoActivo tipoActivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacion_id")
    private Organizacion organizacion;

    @Column(length = 500)
    private String imagenUrl;

    @Column(length = 200)
    private String imagenCredito;

    @Column(length = 500)
    private String enlaceUrl;

    private BigDecimal precioOrientativo;

    private boolean gratuito;

    // Accesibilidad
    private boolean accesoSinEscalones;
    private boolean aseosAdaptados;
    private boolean bucleMagnetico;
    private boolean lenguaSignos;
    private boolean subtitulado;
    private boolean sesionTranquila;
    private boolean lecturaFacil;

    protected Activo() { }
}