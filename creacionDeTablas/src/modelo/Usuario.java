package modelo;

public class Usuario implements Comparable<Usuario> {
    private int id;
    private String nombreUsuario;
    private String email;
    private String contrasenia;
    private int idDatosPersonales;

    public Usuario() {}

    public Usuario(String nombreUsuario, String email, String contrasenia, int idDatosPersonales) {
        this.nombreUsuario = nombreUsuario;
        this.email = email;
        this.contrasenia = contrasenia;
        this.idDatosPersonales = idDatosPersonales;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public int getIdDatosPersonales() {
        return idDatosPersonales;
    }

    public void setIdDatosPersonales(int idDatosPersonales) {
        this.idDatosPersonales = idDatosPersonales;
    }
    
    @Override
    public int compareTo(Usuario otro) {
        return this.nombreUsuario.compareToIgnoreCase(otro.nombreUsuario);
    }

    @Override
    public String toString() {
        return "Usuario: " + nombreUsuario + " | Email: " + email;
    }
}
