package modelo;

public class Pelicula  extends Contenido implements Comparable<Pelicula>{

public Pelicula() {	
}

@Override
public void imprimir() {
    System.out.println("Película: " + getTitulo());
    System.out.println("Género: " + getGenero());
    System.out.println("Duración: " + getDuracion() + " minutos");
    //de existir el director imprime Apellido, nombre; caso contrario imprime Desconocido.
    System.out.println("Director: " +
        (getDirector() != null ? getDirector().getApellido() + ", " + getDirector().getNombres() : "Desconocido"));
    System.out.println("Resumen: " + getResumen());
    System.out.println("-----------------------------");
}

@Override 
public int compareTo(Pelicula otra) {
    return this.getTitulo().compareToIgnoreCase(otra.getTitulo());
}


}

