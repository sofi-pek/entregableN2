package database;
import java.sql.SQLException;
import java.util.List;

import modelo.DatosPersonales;

/*
 * Esta clase representa el acceso a datos de una persona.
 * 
 * @author RocíoSofía
 * @version 2.0
 */

public interface DatosPersonalesDAO {
    void insertar(DatosPersonales dp);
 // Busca por DNI
    DatosPersonales encontrarPorDni(int dni) throws SQLException;
 // Busca por ID
    DatosPersonales encontrarPorId(int id) throws SQLException;
    void guardar(DatosPersonales dp);
    List<DatosPersonales> cargar() throws SQLException;
    void eliminar(DatosPersonales dp, int dni, int id);
}