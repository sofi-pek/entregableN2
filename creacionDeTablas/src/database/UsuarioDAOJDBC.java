package database;

import java.sql.*;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import modelo.Usuario;

public class UsuarioDAOJDBC implements UsuarioDAO {

    private Connection conn;

    public UsuarioDAOJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void guardar(Usuario usuario) {
        String sql = "INSERT INTO USUARIO (NOMBRE_USUARIO, EMAIL, CONTRASENIA, ID_DATOS_PERSONALES) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario.getNombreUsuario());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, usuario.getContrasenia());
            pstmt.setInt(4, usuario.getIdDatosPersonales());
            pstmt.executeUpdate();
            System.out.println("Usuario guardado correctamente en la base de datos.");
        } catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
        }
    }
    
    public Usuario validarIngreso(String nombreUsuario, String contrasenia) {
        String sql = "SELECT * FROM USUARIO WHERE NOMBRE_USUARIO = ? AND CONTRASENIA = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombreUsuario);
            pstmt.setString(2, contrasenia);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("ID"));
                u.setNombreUsuario(rs.getString("NOMBRE_USUARIO"));
                u.setEmail(rs.getString("EMAIL"));
                u.setContrasenia(rs.getString("CONTRASENIA"));
                u.setIdDatosPersonales(rs.getInt("ID_DATOS_PERSONALES"));

                return u; //usuario y contraseña validos
            }

        } catch (SQLException e) {
            System.out.println(" Error al validar ingreso: " + e.getMessage());
        }

        return null; // usuario o contraseña incorrectos
    }

    @Override
    public Usuario encontrar(int id) {
        Usuario u = null;
        String sql = "SELECT * FROM USUARIO WHERE ID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                u = new Usuario();
                u.setId(rs.getInt("ID"));
                u.setNombreUsuario(rs.getString("NOMBRE_USUARIO"));
                u.setEmail(rs.getString("EMAIL"));
                u.setContrasenia(rs.getString("CONTRASENIA"));
                u.setIdDatosPersonales(rs.getInt("ID_DATOS_PERSONALES"));
            }
        } catch (SQLException e) {
            System.out.println("Error al encontrar usuario por ID: " + e.getMessage());
        }
        return u;
    }
    
    public void eliminar(Usuario u, int id, String nombreUsuario) {
    	String sql = "";
        Object parametro = null;
        Scanner sc = new Scanner(System.in);
        
        if(id != 0) {
        	parametro = id;
            sql = "DELETE FROM USUARIO WHERE ID = ?";
	
        }else
        	if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
                parametro = nombreUsuario;
                sql = "DELETE FROM USUARIO WHERE NOMBRE_USUARIO = ?";
        	}
        
        System.out.print("¿Confirma que desea eliminar el usuario? (S/N): ");
        String confirmar = sc.nextLine();
        if (!confirmar.equalsIgnoreCase("S")) {
            System.out.println("Operacion cancelada por el usuario.");
            sc.close();
            return;
        }

        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, parametro);
            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario eliminado correctamente.");
            } else {
                System.out.println("No se ha encontrado ningun usuario con el valor especificado.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
        
        sc.close();
    }
    
    @Override
    public List<Usuario> cargar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM USUARIO";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("ID"));
                u.setNombreUsuario(rs.getString("NOMBRE_USUARIO"));
                u.setEmail(rs.getString("EMAIL"));
                u.setContrasenia(rs.getString("CONTRASENIA"));
                u.setIdDatosPersonales(rs.getInt("ID_DATOS_PERSONALES"));
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }
        return lista;
    }
}
