package modelo;

import java.util.List;

public interface IAutorDAO {
    Autor insert(Autor autor);
    Autor update(Autor autor);
    void delete(Long id);            // delete físico o soft delete según examen
    Autor findById(Long id);         // puede devolver sin publicaciones
    Autor findByIdWithPublicaciones(Long id); // carga publicaciones
    List<Autor> findAll();
}
