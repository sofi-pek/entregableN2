package database;
import java.util.List;
import modelo.Pelicula;

/*
 * Esta clase representa el acceso a datos de peliculas.
 * 
 * @author RocíoSofía
 * @version 2.0
 */

public interface PeliculaDAO {
	void insertar (Pelicula p);
    void guardar (Pelicula p);
    List<Pelicula> listar(); //devuelve todas las peliculas de la tabla.
    void eliminar (Pelicula p, int id, String titulo);

}
