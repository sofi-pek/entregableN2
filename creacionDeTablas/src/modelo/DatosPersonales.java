package modelo;
/**
 * Clase que representa a una persona dentro del sistema.
 * Contiene información personal básica como nombre, apellido y DNI.
 * Esta clase puede ser utilizada como base para usuarios, clientes
 * u otras entidades que requieran información personal.
 * 
 * @author RocíoSofía
 * @version 2.0
 */
public class DatosPersonales {
	private String nombres;
	private String apellido;
	private Integer dni;
	private int id; 
	/**
     * Constructor vacío de Persona.
     * Permite crear una instancia sin inicializar atributos.
     */
	public DatosPersonales() {
		
	}
	/**
     * Obtiene el nombre de la persona.
     *
     * @return nombre de la persona
     */
	public String getNombres() {
		return nombres;
	}
	 /**
     * Modifica el nombre de la persona.
     *
     * @param nombre nuevo nombre
     */
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	 /**
     * Obtiene el apellido de la persona.
     *
     * @return apellido de la persona
     */
	public String getApellido() {
		return apellido;
	}
	/**
     * Modifica el apellido de la persona.
     *
     * @param apellido nuevo apellido
     */
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	   /**
     * Obtiene el DNI de la persona.
     *
     * @return DNI de la persona
     */
	public Integer getDni() {
		return dni;
	}
	 /**
     * Modifica el DNI de la persona.
     *
     * @param dni nuevo DNI
     */
	public void setDni(Integer dni) {
		this.dni = dni;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

}
