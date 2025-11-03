package database;

import modelo.DatosPersonales;
import java.sql.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class DatosPersonalesDAOJDBC implements DatosPersonalesDAO {
    private Connection conn;

    public DatosPersonalesDAOJDBC(Connection conn) {
        this.conn = conn;
    }
    
    @Override
    public void insertar(DatosPersonales dp) {
        String sql = "INSERT INTO DATOS_PERSONALES (NOMBRES, APELLIDO, DNI) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dp.getNombres());
            pstmt.setString(2, dp.getApellido());
            pstmt.setInt(3, dp.getDni());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar datos: " + e.getMessage());
        }
    }
    @Override
    public DatosPersonales encontrarPorDni(int dni) {
        DatosPersonales dp = null;
        try {
            Connection con = MyConnection.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT * FROM DATOS_PERSONALES WHERE DNI = " + dni
            );

            if (rs.next()) {
                dp = new DatosPersonales();
                dp.setId(rs.getInt("ID"));
                dp.setNombres(rs.getString("NOMBRES"));
                dp.setApellido(rs.getString("APELLIDO"));
                dp.setDni(rs.getInt("DNI"));
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar por DNI: " + e.getMessage());
        }
        return dp;
}
    
    @Override
    public DatosPersonales encontrarPorId(int id) throws SQLException { 
        String sql = "SELECT * FROM DATOS_PERSONALES WHERE ID = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        DatosPersonales dp = null;
        if (rs.next()) {
            dp = new DatosPersonales();
            dp.setId(rs.getInt("ID"));
            dp.setNombres(rs.getString("NOMBRES"));
            dp.setApellido(rs.getString("APELLIDO"));
            dp.setDni(rs.getInt("DNI"));
        }

        rs.close();
        ps.close();
        return dp;
    }
    
    @Override
    public void guardar(DatosPersonales dp) {
        try {
            Connection con = MyConnection.getCon();
            String sql = "INSERT INTO DATOS_PERSONALES (NOMBRES, APELLIDO, DNI) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, dp.getNombres());
            ps.setString(2, dp.getApellido());
            ps.setInt(3, dp.getDni());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar los datos personales: " + e.getMessage());
        }
    }
    
    @Override
    public List<DatosPersonales> cargar() throws SQLException {
        String sql = "SELECT * FROM DATOS_PERSONALES";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        List<DatosPersonales> lista = new ArrayList<>();
        while (rs.next()) {
            DatosPersonales dp = new DatosPersonales();
            dp.setId(rs.getInt("ID"));
            dp.setNombres(rs.getString("NOMBRES"));
            dp.setApellido(rs.getString("APELLIDO"));
            dp.setDni(rs.getInt("DNI"));
            lista.add(dp);
        }

        rs.close();
        st.close();
        return lista;
    }
    
    @Override
    public void eliminar(DatosPersonales dp,  int dni, int id) {
    	String sql = "";
        int parametro = 0;
        Scanner sc = new Scanner(System.in);
        
        if(dni != 0) {
        	parametro = dp.getDni();
            sql = "DELETE FROM DATOS_PERSONALES WHERE DNI = ?";
	
        }else
        	if (id != 0) {
        		parametro = dp.getId();
        		sql = "DELETE FROM DATOS_PESONALES WHERE ID = ?";
        	}
        
        System.out.print("¿Confirma que desea eliminar el registro? (S/N): ");
        String confirmar = sc.nextLine();
        if (!confirmar.equalsIgnoreCase("S")) {
            System.out.println("Operacion cancelada por el usuario.");
            sc.close();
            return;
        }
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, parametro);
            int filas = pstmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Registro eliminado correctamente de la base de datos.");
            } else {
                System.out.println("No se encontro ningun registro con el valor indicado en la base de datos.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
        sc.close();
    }
}