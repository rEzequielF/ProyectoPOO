import modelo.AnioPublicacion;
import modelo.IAnioPublicacionDAO;
import modelo.ImplAnioPublicacionDAO;
import modelo.IPublicacionDAO;
import modelo.ImplPublicacionDAO;
import modelo.Publicacion;
import modelo.EntityManagerAdmin;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        IAnioPublicacionDAO anioDao = new ImplAnioPublicacionDAO();
        IPublicacionDAO pubDao = new ImplPublicacionDAO();

        try {
            AnioPublicacion anio2025 = new AnioPublicacion(2025, "Publicaciones 2025");
            anioDao.insert(anio2025);

            Publicacion p1 = new Publicacion(LocalDate.now(), "Título A", "Contenido A");
            Publicacion p2 = new Publicacion(LocalDate.now().minusDays(10), "Título B", "Contenido B");

            anio2025.addPublicacion(p1);
            anio2025.addPublicacion(p2);

            pubDao.insert(p1);
            pubDao.insert(p2);

            System.out.println("Todas las publicaciones:");
            List<Publicacion> todas = pubDao.findAll();
            todas.forEach(System.out::println);

            System.out.println("\nPublicaciones del 2025:");
            List<Publicacion> delAnio = pubDao.findByAnio(2025);
            delAnio.forEach(System.out::println);

        } finally {
            EntityManagerAdmin.closeFactory();
        }
    }
}
