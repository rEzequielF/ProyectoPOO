package modelo;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "publicacion")
public class Publicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "titulo", length = 250, nullable = false)
    private String titulo;

    @Column(name = "contenido", length = 2000)
    private String contenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anio_publicacion_id")
    private AnioPublicacion anioPublicacion;

    public Publicacion() {}

    public Publicacion(LocalDate fecha, String titulo, String contenido) {
        this.fecha = fecha;
        this.titulo = titulo;
        this.contenido = contenido;
    }

    public Long getId() { return id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public AnioPublicacion getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(AnioPublicacion anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    @Override
    public String toString() {
        String anioInfo = (anioPublicacion != null) ? String.valueOf(anioPublicacion.getAnio()) : "sin año";
        return "Publicacion{" +
                "id=" + id +
                ", fecha=" + fecha +
                ", titulo='" + titulo + '\'' +
                ", anio=" + anioInfo +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Publicacion)) return false;
        Publicacion that = (Publicacion) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}