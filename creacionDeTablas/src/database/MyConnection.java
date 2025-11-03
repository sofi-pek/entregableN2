package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
	private static final String URL = "jdbc:sqlite:./Plataforma.db";
    private static Connection con = null;

    // Bloque estático: se ejecuta una sola vez cuando se carga la clase
    static {
        try {
        	if (con == null || con.isClosed()) {
                con = DriverManager.getConnection(URL);
        	}
        } catch (SQLException e) {
            System.out.println("Error de SQL: " + e.getMessage());
        }
    }

    // Método público para obtener la conexión
    public static Connection getCon() {
        return con;
    }

    // Constructor privado para evitar instanciar la clase
    private MyConnection() { }
}
