package modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "autor")
@NamedQueries({
        @NamedQuery(name = "Autor.findAll", query = "SELECT a FROM Autor a"),
        @NamedQuery(name = "Autor.findByIdWithPublicaciones",
                query = "SELECT a FROM Autor a LEFT JOIN FETCH a.publicaciones WHERE a.id = :id")
})
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 200)
    private String bio;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Publicacion> publicaciones = new ArrayList<>();

    public Autor() {}

    public Autor(String nombre, String bio) {
        this.nombre = nombre;
        this.bio = bio;
    }

    // helpers para mantener la bidireccionalidad
    public void addPublicacion(Publicacion p) {
        publicaciones.add(p);
        p.setAutor(this);
    }

    public void removePublicacion(Publicacion p) {
        publicaciones.remove(p);
        p.setAutor(null);
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public List<Publicacion> getPublicaciones() { return publicaciones; }
    public void setPublicaciones(List<Publicacion> publicaciones) { this.publicaciones = publicaciones; }

    @Override
    public String toString() {
        return "Autor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", bio='" + bio + '\'' +
                ", publicaciones=" + publicaciones.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Autor)) return false;
        Autor autor = (Autor) o;
        return Objects.equals(id, autor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}