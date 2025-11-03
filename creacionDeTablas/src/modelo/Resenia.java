package modelo;

import java.time.LocalDateTime;

public class Resenia {
	private int calificacion;
	private String comentario;
	private int aprobado;
	private LocalDateTime fechayhora;
	private int id;
	private int idUsuario;
	private int idPelicula;
	
	public Resenia() {
		
	}
	
	public Resenia(int calificacion, String comentario, int aprobado, LocalDateTime fechayhora, int idUsuario, int idPelicula) {
		this.calificacion = calificacion;
		this.comentario = comentario;
		this.aprobado = aprobado;
		this.fechayhora = fechayhora;
		this.idUsuario = idUsuario;
		this.idPelicula = idPelicula;
	}

	public int getCalificacion() {
		return calificacion;
	}

	public void setCalificacion(int calificacion) {
		this.calificacion = calificacion;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public int getAprobado() {
		return aprobado;
	}

	public void setAprobado(int aprobado) {
		this.aprobado = aprobado;
	}

	public LocalDateTime getFechayhora() {
		return fechayhora;
	}

	public void setFechayhora(LocalDateTime fechayhora) {
		this.fechayhora = fechayhora;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public int getIdPelicula() {
		return idPelicula;
	}

	public void setIdPelicula(int idPelicula) {
		this.idPelicula = idPelicula;
	}
	
	
}
