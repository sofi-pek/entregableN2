package comparadores;
import modelo.Usuario;

import java.util.Comparator;

public class ComparadorEmail implements Comparator<Usuario> {
    @Override
    public int compare(Usuario u1, Usuario u2) {
        return u1.getEmail().compareTo(u2.getEmail());
    }
}
