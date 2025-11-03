package database;

import java.util.List;
import modelo.Resenia;


public interface ReseniaDAO {
	void guardar(Resenia r);
	void eliminar(Resenia r, int id);
	void aprobarResenia(int idResenia);
	List<Resenia> listarNoAprobadas();

}
