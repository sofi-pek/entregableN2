package database;

import java.util.List;
import modelo.Usuario;

public interface UsuarioDAO {
    void guardar(Usuario usuario);
    Usuario validarIngreso(String nombreUsuario, String contrasenia);
    Usuario encontrar(int id);
    void eliminar(Usuario usuario, int id, String nombre);
    List<Usuario> cargar();
}