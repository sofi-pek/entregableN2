package database;

import java.sql.*;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import modelo.Resenia;


public class ReseniaDAOJDBC implements ReseniaDAO {
	
	private Connection conn;
	
	public ReseniaDAOJDBC (Connection conn) {
		this.conn = conn;
	}
	
	@Override
	public void guardar(Resenia resenia){
		String sql = "INSERT INTO RESENIA(CALIFICIACION, COMENTARIO, APROBADO, FECHA_HORA, ID_USUARIO, ID_PELICULA VALUES (?,?,?,?,?,?) ";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setInt(1, resenia.getCalificacion());
			pstmt.setString(2, resenia.getComentario());
			pstmt.setInt(3, resenia.getAprobado());
			pstmt.setString(4, resenia.getFechayhora().toString());
			pstmt.setInt(5, resenia.getIdUsuario());
			pstmt.setInt(6, resenia.getIdPelicula());
			pstmt.executeUpdate();
			 System.out.println("Reseña guardada correctamente en la base de datos.");
		}
		catch(SQLException e) {
            System.out.println("Error al guardar reseña: " + e.getMessage());
        }
	}
	
	@Override
	public void eliminar (Resenia r, int id) {
		Scanner sc = new Scanner(System.in);
        
        String sql = "";
        int parametro = 0;
        
        parametro = id;
        if ((int) parametro == 0)
        	System.out.println("El ID no se encuentra definido en Pelicula.");
        
        sql = "DELETE FROM PELICULA WHERE ID = ?";

        System.out.print("¿Confirma que desea eliminar la reseña? (S/N): ");
        String confirmar = sc.nextLine();
        
        if (!confirmar.equalsIgnoreCase("S")) {
            System.out.println("La operacion fue cancelada por el usuario.");
            sc.close();
            return;
        }

        // realiza la eliminacion
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, parametro);
            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Reseña eliminada correctamente.");
            } else {
                System.out.println("No se encontro reseña con ese id.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar reseña: " + e.getMessage());
        }
        
        sc.close();
	}
	
	public List<Resenia> listarNoAprobadas() {
	    List<Resenia> lista = new ArrayList<>();
	    String sql = "SELECT * FROM RESENIA WHERE APROBADA = 0";
	    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        ResultSet rs = pstmt.executeQuery();
	        while (rs.next()) {
	            Resenia r = new Resenia();
	            r.setId(rs.getInt("ID"));
	            lista.add(r);
	        }
	    } catch (SQLException e) {
	        System.out.println("Error al listar reseñas no aprobadas: " + e.getMessage());
	    }
	    return lista;
	}
	public void aprobarResenia(int idResenia) {
	    String sql = "UPDATE RESENIA SET APROBADA = 1 WHERE ID = ?";
	    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, idResenia);
	        pstmt.executeUpdate();
	    } catch (SQLException e) {
	        System.out.println("Error al aprobar reseña: " + e.getMessage());
	    }
	}

}
