package modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "anio_publicacion")
@NamedQueries({
        @NamedQuery(name = "AnioPublicacion.findAll", query = "SELECT a FROM AnioPublicacion a"),
        @NamedQuery(name = "AnioPublicacion.findByAnio", query = "SELECT a FROM AnioPublicacion a WHERE a.anio = :anio")
})
public class AnioPublicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int anio;

    @Column(length = 200)
    private String descripcion;

    @OneToMany(mappedBy = "anioPublicacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Publicacion> publicaciones = new ArrayList<>();

    public AnioPublicacion() {}

    public AnioPublicacion(int anio, String descripcion) {
        this.anio = anio;
        this.descripcion = descripcion;
    }

    public void addPublicacion(Publicacion p) {
        if (p != null) {
            publicaciones.add(p);
            p.setAnioPublicacion(this);
        }
    }

    public void removePublicacion(Publicacion p) {
        if (p != null) {
            publicaciones.remove(p);
            p.setAnioPublicacion(null);
        }
    }

    public Long getId() { return id; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<Publicacion> getPublicaciones() { return publicaciones; }
    public void setPublicaciones(List<Publicacion> publicaciones) {
        this.publicaciones = publicaciones != null ? publicaciones : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "AnioPublicacion{" +
                "id=" + id +
                ", anio=" + anio +
                ", descripcion='" + descripcion + '\'' +
                ", publicaciones=" + publicaciones.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnioPublicacion)) return false;
        AnioPublicacion that = (AnioPublicacion) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
