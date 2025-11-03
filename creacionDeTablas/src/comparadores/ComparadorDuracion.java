package comparadores;

import java.util.Comparator;

import modelo.Pelicula;

public class ComparadorDuracion implements Comparator<Pelicula>{
	    @Override
	    public int compare(Pelicula p1, Pelicula p2) {
	        return Double.compare(p1.getDuracion(), p2.getDuracion());
	    }
}
