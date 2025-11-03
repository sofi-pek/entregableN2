package comparadores;
import modelo.Usuario;

import java.util.Comparator;

public class ComparadorNombreUsuario implements Comparator<Usuario> {
    @Override
    public int compare(Usuario u1, Usuario u2) {
        return u1.getNombreUsuario().compareTo(u2.getNombreUsuario());
    }
}
