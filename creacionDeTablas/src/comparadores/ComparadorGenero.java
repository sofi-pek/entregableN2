package comparadores;

import java.util.Comparator;

import modelo.Pelicula;

public class ComparadorGenero implements Comparator<Pelicula> {
	    @Override
	    public int compare(Pelicula p1, Pelicula p2) {
	        return p1.getGenero().toString().compareToIgnoreCase(p2.getGenero().toString());
	    }

}
