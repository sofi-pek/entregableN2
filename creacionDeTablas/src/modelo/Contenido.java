package modelo;

/**
 * Clase que representa una pelicula dentro del sistema.
 * Contiene informacion de la pelicula como titulo, resumen, duracion,
 * director, genero.
 * 
 * * Esta clase puede ser utilizada como base de datos de peliculas.
 * 
 * @author RocíoSofía
 * @version 2.0
 */

public class Contenido {
	private int id;
	private Genero genero;
	private String titulo;
	private String resumen;
	private DatosPersonales director;
	private double duracion;
	
	/*
	 * Constructor vacio de Contenido.
	 * Permite crear una instancia sin inicializar atributos.
	 */

	public Contenido() {
		
	}
	
	
	public double getDuracion() {
		return duracion;
	}

	public void setDuracion(double duracion) {
		this.duracion = duracion;
	}

	public Genero getGenero() {
		return genero;
	}
	
	public void setGenero(Genero genero) {
		this.genero = genero;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public String getResumen() {
		return resumen;
	}
	
	public void setResumen(String resumen) {
		this.resumen = resumen;
	}
	
	public DatosPersonales getDirector() {
		return director;
	}
	
	public void setDirector(DatosPersonales director) {
		this.director = director;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public void imprimir() {// para imprimir datos
	}


	public int compareTo(Pelicula otra) {//para poder comparar peliculas
		return 0;
	}
	
	
}
