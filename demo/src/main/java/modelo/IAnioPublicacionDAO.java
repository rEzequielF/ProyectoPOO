package modelo;

import java.util.List;

public interface IAnioPublicacionDAO {
    AnioPublicacion insert(AnioPublicacion a);
    AnioPublicacion update(AnioPublicacion a);
    void delete(Long id);
    AnioPublicacion findById(Long id);
    List<AnioPublicacion> findAll();
}
