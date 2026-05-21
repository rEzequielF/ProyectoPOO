package modelo;

import java.util.List;

public interface IPublicacionDAO {
    Publicacion insert(Publicacion p);
    Publicacion update(Publicacion p);
    void delete(Long id);
    Publicacion findById(Long id);
    List<Publicacion> findAll();
    List<Publicacion> findByAnio(int anio);
}
