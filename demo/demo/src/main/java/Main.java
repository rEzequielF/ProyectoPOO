import modelo.Publicacion;
import modelo.EntityManagerAdmin;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        IAutorDAO autorDAO = new ImplAutorDAO();
        try {
            Autor autor = new Autor("Gabriel García", "Escritor nicaragüense");
            autor.addPublicacion(new Publicacion(LocalDate.now(), "Cuento A", "Contenido A"));
            autor.addPublicacion(new Publicacion(LocalDate.now().minusDays(10), "Cuento B", "Contenido B"));

            autorDAO.insert(autor);

            System.out.println("Autor insertado con id: " + autor.getId());

            Autor loaded = autorDAO.findByIdWithPublicaciones(autor.getId());
            if (loaded == null) {
                System.out.println("No se encontró el autor con id: " + autor.getId());
            } else {
                System.out.println("Autor cargado: " + loaded);
                List<Publicacion> pubs = loaded.getPublicaciones();
                System.out.println("Publicaciones (" + pubs.size() + "):");
                pubs.forEach(System.out::println);
            }

            if (loaded != null) {
                loaded.addPublicacion(new Publicacion(LocalDate.now(), "Cuento C", "Contenido C"));
                autorDAO.update(loaded);

                Autor reloaded = autorDAO.findByIdWithPublicaciones(loaded.getId());
                int total = (reloaded != null && reloaded.getPublicaciones() != null) ? reloaded.getPublicaciones().size() : 0;
                System.out.println("Después de añadir publicación, total: " + total);
            }
        } catch (Exception ex) {
            System.err.println("Error en la ejecución: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            EntityManagerAdmin.closeFactory();
        }
    }
}
