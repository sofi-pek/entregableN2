package database;

import java.sql.*;

import modelo.DatosPersonales;
import modelo.Genero;
import modelo.Pelicula;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PeliculaDAOJDBC implements PeliculaDAO{
	private Connection conn;
	
	public PeliculaDAOJDBC(Connection conn) {
		this.conn = conn;
	}
	
	@Override
	public void insertar(Pelicula p) {
		String sql = "INSERT INTO PELICULA (GENERO, TITULO, RESUMEN, DIRECTOR, DURACION) VALUES (?,?,?,?,?)";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)){
			pstmt.setString(1, p.getGenero().name());
			pstmt.setString(2, p.getTitulo());
			pstmt.setString(3, p.getResumen());
			pstmt.setString(4, p.getDirector().getApellido()+", "+ p.getDirector().getNombres());
			pstmt.setDouble(5, p.getDuracion());
			pstmt.executeUpdate();
			} catch (SQLException e) {
				System.out.println("Error al insertar datos: " + e.getMessage());
			}
	}
	
	@Override
	public void guardar (Pelicula p) {
		try {
			Connection con = MyConnection.getCon();
			String sql = "INSERT INTO PELICULA (GENERO, TITULO, RESUMEN, DIRECTOR, DURACION) VALUES (?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, p.getGenero().name());
			ps.setString(2, p.getTitulo());
			ps.setString(3, p.getResumen());
			ps.setString(4, p.getDirector().getApellido()+", "+ p.getDirector().getNombres());
			ps.setDouble(5, p.getDuracion());
			ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar los datos : " + e.getMessage());
        }
	}
	
	  @Override
	    public List<Pelicula> listar() {
	        List<Pelicula> peliculas = new ArrayList<>();

	        String sql = "SELECT * FROM PELICULA";

	        try (Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                Pelicula p = new Pelicula();

	                // Asignar los campos de la tabla al objeto Pelicula.
	                p.setTitulo(rs.getString("TITULO"));
	                p.setResumen(rs.getString("RESUMEN"));
	                p.setDuracion(rs.getDouble("DURACION"));

	                // Convierte el texto del campo GENERO en enum.
	                String generoTexto = rs.getString("GENERO");
	                if (generoTexto != null && !generoTexto.isEmpty()) {
	                    p.setGenero(Genero.valueOf(generoTexto));
	                }

	                // Director se guarda como texto "Apellido, Nombre"
	                DatosPersonales dir = new DatosPersonales();
	                dir.setApellido(rs.getString("DIRECTOR")); //Almacena los datos de la columna DIRECTOR.
	          
	                p.setDirector(dir);

	                peliculas.add(p);
	            }

	        } catch (SQLException e) {
	            System.out.println("Error al listar películas: " + e.getMessage());
	        }

	        return peliculas;
	    }
	  
	  
	  @Override
	  public void eliminar (Pelicula p, int id, String titulo){
		  String sql = "";
		  Object parametro = null;
		  Scanner sc = new Scanner(System.in);
		  
		  if(id != 0) {
	        	parametro = id;
	            sql = "DELETE FROM PELICULA WHERE ID = ?";
		
	        }else
	        	if (titulo != null && !titulo.isEmpty()) {
	                parametro = titulo;
	                sql = "DELETE FROM PELICULA WHERE TITULO = ?";
	        	}
	        

		  System.out.print("¿Confirma que desea eliminar la película? (S/N): ");
		  String confirmar = sc.nextLine();
		  if (!confirmar.equalsIgnoreCase("S")) {
			  System.out.println("La operacion fue cancelada por el usuario.");
			  sc.close(); //cierra el scanner por si se cancela la operacion
			  return;
	        }

		  // realiza la eliminacion
		  try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			  pstmt.setObject(1, parametro);
			  int filas = pstmt.executeUpdate();

			  if (filas > 0) {
				  System.out.println("Pelicula eliminada correctamente.");
				  } else {
					  System.out.println("No se encontro película con ese criterio.");
	            }

	        } catch (SQLException e) {
	            System.out.println("Error al eliminar pelicula: " + e.getMessage());
	        }
	        
	        sc.close(); //cierra el scanner luego de realizar la eliminacion.
	  }
}
