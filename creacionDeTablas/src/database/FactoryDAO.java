package database;
import java.sql.*;

public class FactoryDAO {
	
	private static Connection conn = MyConnection.getCon();
	
	public static PeliculaDAO getPeliculaDAO() {
		return new PeliculaDAOJDBC(conn);
	}
	
	public static DatosPersonalesDAO getDatosPersonalesDAO() {
		return new DatosPersonalesDAOJDBC(conn);
	}
	
	public static UsuarioDAO getUsarioDAO() {
		return new UsuarioDAOJDBC(conn); 
	}
	
	public static ReseniaDAO getReseniaDAO() {
		return new ReseniaDAOJDBC(conn); 
	}

}
