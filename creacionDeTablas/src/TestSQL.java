import java.sql.*;
import modelo.DatosPersonales;
import modelo.Pelicula;
import modelo.Genero;
import modelo.Usuario;
import modelo.Resenia;
import database.MyConnection;
import database.PeliculaDAO;
import database.DatosPersonalesDAO;
import database.FactoryDAO;
import database.UsuarioDAO;
import database.ReseniaDAO;
import java.util.Scanner;
import java.util.List;
import java.util.Arrays;

public class TestSQL {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
 
        try (Connection conn = MyConnection.getCon()) {
            System.out.println("Conexión establecida correctamente.");
            creacionDeTablasEnBD(conn);
            System.out.println(" Tabla creada correctamente.");
            System.out.println("--------------------------------");
            System.out.println("/n Ingrese registro que desea realizar");
            System.out.println("1. DATOS PERSONALES");
            System.out.println("2. USUARIO");
            System.out.println("3. PELICULA");
            System.out.println("4. RESEÑA");
            
            int eleccion = sc.nextInt();
            sc.nextLine();//limpia el scanner;
            
            switch(eleccion) {
            case 1: 
            	  ejecutarRegistroDatosPersonales(conn);
            	  break;
            case 2:
            	ejecutarRegistroUsuario(conn);
            	break;
            case 3:
            	ejecutarRegistroPelicula(conn);
            	break;
            case 4:
            	ejecutarRegistroResenia(conn);
            	ejecutarAprobacionResenia(conn);
            	break;
            default: System.out.println("Opcion no valida. Operacion cancelada");
            }
            
            System.out.println("/n Desea eliminar un REGISTRO S/N");
            String respuesta = sc.nextLine();
            if (respuesta.equalsIgnoreCase("S")) { //ignorecase es para que ignore si se escribio "s" o "S"
            	eliminarRegistros(conn);
            }
            
            System.out.println("/n Desea ver lista Usuario o Peliculas S/N");
            String respuestaUsuario = sc.nextLine();
            if (respuestaUsuario.equalsIgnoreCase("S")) { 
            	System.out.println("/n Ingrese que lista que desea ver");
            	System.out.println("/n 1. Usuarios /n 2. Peliculas /n 3.Ambos");
            	eleccion = sc.nextInt();
            	sc.nextLine(); //limpia el scanner
            	
            	switch(eleccion){
            	case 1:
            		ejecutarListarUsuarios();
            		break;
            	case 2: 
            		ejecutarListarPeliculas();
            		break;
            	case 3: 
            		ejecutarListarUsuarios();
                    ejecutarListarPeliculas();
                    break;
                default:
                	System.out.println("Opcion no valida");
            	}
            	
            }
        } catch (SQLException e) {
            System.out.println(" Error: " + e.getMessage());
        }
        
        sc.close();
    }
        
  private static void ejecutarRegistroDatosPersonales(Connection conn) throws SQLException {      
        Scanner sc = new Scanner(System.in);
        
        DatosPersonalesDAO dao = FactoryDAO.getDatosPersonalesDAO();
        DatosPersonales dp = new DatosPersonales();
        
        String nombre = "";
        String apellido = "";
        int dni = 0;
        
        // acá valida el nombre, cuando el nombre sea valido deja de entrar al while, sino se vuelve a ingresar
        boolean nombreValido = false;
        while (!nombreValido) {
            System.out.print("Ingrese nombres: ");
            nombre = sc.nextLine();

            if (nombre.equals("")) {
                System.out.println("El nombre no puede estar vacío.");
            } else if (!soloLetras(nombre)) {  // 
                System.out.println("El nombre no puede contener números ni símbolos.");
            } else {
                nombreValido = true;
            }
        }
        
        // acá hace lo mismo que arriba, solo que valida esta vez el apellido
        boolean apellidoValido = false;
        while (!apellidoValido) {
            System.out.print("Ingrese apellido: ");
            apellido = sc.nextLine();

            if (apellido.equals("")) {
                System.out.println("El apellido no puede estar vacío.");
            } else if (!soloLetras(apellido)) {
                System.out.println("El apellido no puede contener números ni símbolos.");
            } else {
                apellidoValido = true;
            }
        }
        
     // verifica si es valido el dni
        boolean dniValido = false;
        while (!dniValido) {
            System.out.print("Ingrese DNI: ");
            String dniTexto = sc.nextLine();

            if (dniTexto.equals("")) {
                System.out.println("El DNI no puede estar vacío.");
                continue;
            }

            boolean esNumero = true;
            for (int i = 0; i < dniTexto.length(); i++) {
                if (!Character.isDigit(dniTexto.charAt(i))) {
                    esNumero = false;
                    break;
                }
            }

            if (!esNumero) {
                System.out.println("El DNI solo puede contener números.");
                continue;
            }

            dni = Integer.parseInt(dniTexto);  // convierte en Integer a mi dniTexto
        
            // verifica si el dni ya existe en mi base de datos
            DatosPersonales existente = dao.encontrarPorDni(dni);
            if (existente != null) {
                System.out.println("El DNI ingresado ya existe en la base de datos.");
                continue;
            }

            dniValido = true;
        }        
        
        // muestra al usuario los datos que ingresó
        System.out.println("\n--- Datos ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("DNI: " + dni);

        System.out.print("\n¿Son correctos los datos? (S/N): ");
        String respuesta = sc.nextLine();
        if (respuesta.equalsIgnoreCase("S")) { //ignorecase es para que ignore si se escribio en minus o mayus el S
            dp.setNombres(nombre);
            dp.setApellido(apellido);
            dp.setDni(dni);
            dao.guardar(dp);
            System.out.println("\n Datos guardados correctamente.");
        } else {
            System.out.println("\n Operación cancelada. No se guardaron los datos.");
        }
        
        sc.close();

    }
  
  private static void ejecutarRegistroUsuario(Connection conn) throws SQLException {
      Scanner sc = new Scanner(System.in);
      
      DatosPersonalesDAO dpDao = FactoryDAO.getDatosPersonalesDAO();
      UsuarioDAO usuarioDao = FactoryDAO.getUsarioDAO();

      // muestra el listado de personas
      Statement st = conn.createStatement();
      ResultSet rs = st.executeQuery("SELECT ID, NOMBRES, APELLIDO, DNI FROM DATOS_PERSONALES");

      System.out.println("\n--- Listado de personas registradas ---");
      boolean hayPersonas = false;
      while (rs.next()) {
          hayPersonas = true;
          System.out.println(rs.getInt("ID") + " - " + rs.getString("NOMBRES") + " " +
                             rs.getString("APELLIDO") + " (DNI: " + rs.getInt("DNI") + ")");
      }
      rs.close();
      st.close();

      if (!hayPersonas) 
          System.out.println("No hay personas registradas. Primero registre una persona.");
 

      // se elije la persona
      int idPersona = 0;
      boolean idValido = false;
      while (!idValido) {
          System.out.print("\nIngrese el ID de la persona que desea asociar al usuario: ");
          String idTexto = sc.nextLine();
          try {
              idPersona = Integer.parseInt(idTexto);
              // verificamos que el id exista
              PreparedStatement ps = conn.prepareStatement("SELECT * FROM DATOS_PERSONALES WHERE ID = ?");
              ps.setInt(1, idPersona);
              ResultSet r = ps.executeQuery();
              if (r.next()) {
                  idValido = true;
              } else {
                  System.out.println("No existe una persona con ese ID.");
              }
              r.close();
              ps.close();
          } catch (NumberFormatException e) {
              System.out.println("Debe ingresar un número válido.");
          }
      }

      // se ingresan los datos del usuario
      String nombreUsuario = "";
      while (nombreUsuario.isEmpty()) {
          System.out.print("Ingrese nombre de usuario: ");
          nombreUsuario = sc.nextLine();
          if (nombreUsuario.isEmpty()) {
              System.out.println("El nombre de usuario no puede estar vacío.");
          }
      }

      String email = "";
      while (true) {
          System.out.print("Ingrese email: ");
          email = sc.nextLine();
          if (email.isEmpty()) {
              System.out.println("El email no puede estar vacío.");
          } else if (!emailValido(email)) {
              System.out.println("Formato de email inválido. Debe tener el formato xxx@yyy");
          } else {
              break;
          }
      }

      String contrasenia = "";
      while (contrasenia.isEmpty()) {
          System.out.print("Ingrese contraseña: ");
          contrasenia = sc.nextLine();
          if (contrasenia.isEmpty()) {
              System.out.println("La contraseña no puede estar vacía.");
          }
      }

      // mostrar todo lo ingresado
      System.out.println("\n--- Datos del nuevo usuario ---");
      System.out.println("ID Persona: " + idPersona);
      System.out.println("Nombre de usuario: " + nombreUsuario);
      System.out.println("Email: " + email);
      System.out.println("Contraseña: " + contrasenia);

      System.out.print("\n¿Son correctos los datos? (S/N): ");
      String confirm = sc.nextLine();
      if (confirm.equalsIgnoreCase("S")) {
          Usuario nuevoUsuario = new Usuario(nombreUsuario, email, contrasenia, idPersona);
          usuarioDao.guardar(nuevoUsuario);
      } else {
          System.out.println("Operación cancelada. No se guardó el usuario.");
      }
      
      sc.close();
  }
  
  private static void ejecutarRegistroPelicula(Connection conn) throws SQLException {      
      Scanner sc = new Scanner(System.in);
      
      PeliculaDAO dao = FactoryDAO.getPeliculaDAO();
      Pelicula p = new Pelicula();
      Genero genero = null;
      String titulo = "";
      String resumen = "";
      DatosPersonales director = new DatosPersonales();
      String nombreDir = "";
      String apellidoDir = "";
      double duracion = 0;
      
      
      boolean generoValido = false;
      while (!generoValido) {
          System.out.print("Ingrese género (ACCION, COMEDIA, DRAMA, TERROR, CIENCIA_FICCION): ");
          String generoTexto = sc.nextLine().toUpperCase();

          try {
              genero = Genero.valueOf(generoTexto);
              generoValido = true;
          } catch (IllegalArgumentException e) { //Verifica que el genero sea valido.
              System.out.println("Género no válido. Intente nuevamente.");
          }
      }
      
      boolean tituloValido = false;
      while (!tituloValido) {
          System.out.print("Ingrese nombres: ");
          titulo = sc.nextLine();

          if (titulo.equals("")) {
              System.out.println("El nombre no puede estar vacío.");
          } else {
              tituloValido = true;
          }
      }
      
      System.out.print("Ingrese resumen o sinopsis: "); //El resumen puede estar vacio.
      resumen = sc.nextLine();
      
      //verificacion de la duracion de la pelicula que esta medida en minutos
      boolean duracionValida = false;
      while (!duracionValida) {
          try {
              System.out.print("Ingrese duración (en minutos, máximo 300): ");//300 minutos = 5 horas
              duracion = Double.parseDouble(sc.nextLine()); //transforma lo ingresado por el usuario en un double
              if (duracion <= 0) {
                  System.out.println("La duración debe ser mayor que 0.");
              } else if (duracion > 300) {
                  System.out.println("La duración no puede superar las 5 horas (300 minutos).");
              } else {
                  duracionValida = true;
              }
          } catch (NumberFormatException e) { //verifica que lo ingresado sea un numero
              System.out.println("Ingrese un número válido.");
          }
      }
      
      boolean apellidoDirValido = false;
      while (!apellidoDirValido) {
          System.out.print("Ingrese Apellido del director: ");
          apellidoDir = sc.nextLine();
          if (apellidoDir.equals("") ){
              System.out.println("El apellido no puede estar vacío.");
          } else {
        	  apellidoDirValido = true;
          }
      }
      
      boolean nombreDirValido = false;
      while (!nombreDirValido) {
          System.out.print("Ingrese Nombre del director de la pelicula : ");
          nombreDir = sc.nextLine();
          if (nombreDir.equals("")) {
              System.out.println("El nombre no puede estar vacío.");
          } else {
        	  nombreDirValido = true;
          }
      }
      
    
      
      director.setNombres(nombreDir);
      director.setApellido(apellidoDir);    
      p.setDirector(director);
      
   // muestra al usuario los datos de la pelicula que ingresó
      System.out.println("\n--- Datos ingresados ---");
      System.out.println("TITULO: " + titulo);
      System.out.println("GENERO: " + genero);
      System.out.println("DIRECTOR: " + apellidoDir + ", " + nombreDir );
      System.out.println("RESUMEN: " + resumen);
      System.out.println("DURACION: " + duracion);
      
      System.out.print("\n¿Son correctos los datos? (S/N): ");
      String respuesta = sc.nextLine();
      if (respuesta.equalsIgnoreCase("S")) {
          p.setTitulo(titulo);
          p.setGenero(genero);
          p.setDirector(director);
          p.setResumen(resumen);
          p.setDuracion(duracion);
          dao.guardar(p);
          System.out.println("\n Datos guardados correctamente.");
      } else {
          System.out.println("\n Operación cancelada. No se guardaron los datos.");
      }
      
      sc.close();

  }
    
  private static void ejecutarRegistroResenia(Connection conn) throws SQLException {      
      Scanner sc = new Scanner(System.in);
      
      UsuarioDAO u = FactoryDAO.getUsarioDAO();
      PeliculaDAO p = FactoryDAO.getPeliculaDAO();
      List<Pelicula> peliculas = p.listar();
      ReseniaDAO dao = FactoryDAO.getReseniaDAO();
      Resenia r = new Resenia();
      
      //antes de registrar una reseña se verifica que el usuario y contraseña sean validos.
      System.out.print("Ingrese su nombre de usuario: ");
      String nombreUsuario = sc.nextLine();

      System.out.print("Ingrese su contraseña: ");
      String contrasenia = sc.nextLine();
      
      Usuario usuario = u.validarIngreso(nombreUsuario, contrasenia);
      if (usuario == null) System.out.println("Usuario o contraseña incorrectos. No puede registrar una reseña.");
      else System.out.println("-Ingreso exitoso- /n Bienvenido " + usuario.getNombreUsuario());
      
      if (peliculas.isEmpty())
          System.out.println("No se encuentran peliculas registradas en el sistema.");
      else {
    	  System.out.println("\n Peliculas disponibles ");
    	  int i = 1;
    	  for (Pelicula peli : peliculas) {
    		  System.out.println(i + ". " + peli.getTitulo() + " (" + peli.getGenero() + ")");
    		  i++;
    		  }
      }
      
      Pelicula peliculaSeleccionada = null;
      while (peliculaSeleccionada == null) {
          System.out.print("Ingrese el numero de la pelicula que desea reseñar: ");
          try {
              int opcion = Integer.parseInt(sc.nextLine());
              if (opcion >= 1 && opcion <= peliculas.size()) {
                  peliculaSeleccionada = peliculas.get(opcion - 1); //selecciona la pelicula a reseñar.
              } else {
                  System.out.println("Opcion no valida. Intente nuevamente.");
              }
          } catch (NumberFormatException e) {
              System.out.println("Ingrese un numero valido.");
          }
      }
      
      //las calificaciones son del 1 al 5.
      int calificacion = 0;
      while (calificacion < 1 || calificacion > 5) {
          System.out.print("Ingrese calificación (1 a 5): ");
          try {
              calificacion = Integer.parseInt(sc.nextLine());
          } catch (NumberFormatException e) {
              System.out.println("Debe ingresar un calificacion entre 1 y 5.");
          }
      }
      
      //el comentario debe tener como maximo 500 caracteres.
      String comentario = "";
      while (true) { //se va a ejecutar hasta que se ingrese un comentario de al menos 500 caracteres.
          System.out.print("Ingrese comentario (máx. 500 caracteres): ");
          comentario = sc.nextLine();

          if (comentario.isEmpty()) {
              System.out.println("El comentario no puede estar vacio.");
          } else if (comentario.length() > 500) {
              System.out.println("El comentario excede los 500 caracteres. Tiene " + comentario.length() + ".");
          } else {
              break;
          }
      }
      
 
   // se solicita la confirmacion del usuario
      System.out.print("\n¿Desea guardar esta reseña? (S/N): ");
      String confirmacion = sc.nextLine();
      if (confirmacion.equalsIgnoreCase("S")) {
    	    // se guarda en la base de datos
    	    r.setIdUsuario(usuario.getId());            
    	    r.setIdPelicula(peliculaSeleccionada.getId()); 
    	    r.setCalificacion(calificacion);
    	    r.setComentario(comentario);
    	    r.setAprobado(0); // 0 = no aprobada, 1 = aprobada 

    	    dao.guardar(r);

    	    System.out.println("\n Reseña registrada correctamente. Quedará pendiente de aprobación.");
    	} else {
    	    System.out.println("\n Operación cancelada. No se guardó la reseña.");
    	}
      sc.close();
  }
    
    //este metodo lo usamos para validar el nombre y apellido, basicamente valida caracter por caracter que no sea vacio y que sea una letra
    private static boolean soloLetras(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }
    
    private static void eliminarRegistros(Connection connection) throws SQLException {
    	Scanner sc = new Scanner(System.in);
    	
    	DatosPersonalesDAO dpDao = FactoryDAO.getDatosPersonalesDAO();
    	UsuarioDAO uDao = FactoryDAO.getUsarioDAO();
    	PeliculaDAO pDao= FactoryDAO.getPeliculaDAO();
    	ReseniaDAO rDao = FactoryDAO.getReseniaDAO();
    	DatosPersonales dp = new DatosPersonales();
    	Usuario u = new Usuario();
    	Pelicula p = new Pelicula();
    	Resenia r = new Resenia();
    	
    	System.out.println("ELIJA UN REGISTRO A ELIMINAR");
        System.out.println("1. Eliminar DATOS PERSONALES");
        System.out.println("2. Eliminar USUARIO");
        System.out.println("3. Eliminar PELICULA");
        System.out.println("3. Eliminar RESEÑA");
        System.out.print("Opcion: ");
        
        int opcion = sc.nextInt();
        try {
            opcion = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Opcion no valida. Operacion cancelada");
        }
    	
        switch (opcion) {
        case 1:
        	 System.out.println(" Eliminar registro de DATOS_PERSONALES ");
             System.out.println("Seleccione el criterio de eliminación:");
             System.out.println("1. Por ID");
             System.out.println("2. Por DNI");
             System.out.print("Eleccion: ");
             
             int elegir = 0;
             try {
                 elegir = Integer.parseInt(sc.nextLine());
             } catch (NumberFormatException e) {
                 System.out.println("Opcion no valida. Operacion cancelada");
             }
             
             switch(elegir) {
             case 1:
            	 System.out.println("Ingrese el id a eliminar");
            	 try {
                     int id = Integer.parseInt(sc.nextLine());
                     dp.setId(id);
                     dpDao.eliminar(dp, 0, dp.getId());
                 } catch (NumberFormatException e) {
                     System.out.println("ID no valido.");
                 }
             break;
             
             case 2:
            	 System.out.println("Ingrese el dni a eliminar");
            	 try {
                     int dni = Integer.parseInt(sc.nextLine());
                     dp.setDni(dni);
                     dpDao.eliminar(dp, dp.getDni(), 0);
                 } catch (NumberFormatException e) {
                     System.out.println("DNI no valido.");
                 }
             break;
             
             default: 
            	 System.out.println("Eleccion no valida");
             }
        break;
        case 2:
        	System.out.println(" Eliminar registro de USUARIO ");
            System.out.println("Seleccione el criterio de eliminación:");
            System.out.println("1. Por ID");
            System.out.println("2. Por NOMBRE_USUARIO");
            System.out.print("Eleccion: ");
            
            int elegirU = 0;
            try {
                elegirU = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcion no valida. Operacion cancelada");
            }
            
            switch(elegirU) {
            case 1:
            	System.out.println("Ingrese el id a eliminar");
            	try {
                    int id = Integer.parseInt(sc.nextLine());
                    u.setId(id);
                    uDao.eliminar(u, id, null);
                } catch (NumberFormatException e) {
                    System.out.println("ID no valido.");
                }
            break;
            
            case 2:
            	System.out.println("Ingrese el nombre de usuario a eliminar");
            	String nombre = sc.nextLine();
                u.setNombreUsuario(nombre);
                uDao.eliminar(u, 0, nombre); // suponiendo método eliminar por nombre
                break;
     
            default: 
            	System.out.println("Eleccion no valida");
            }
            break;
  
        case 3:
        	System.out.println("Eliminar registro de PELICULA");
            System.out.println("Seleccione el criterio de eliminacion:");
            System.out.println("1. Por ID");
            System.out.println("2. Por TÍTULO");
            System.out.print("Eleccion: ");
            int eleccionPelicula = 0;
            try {
                eleccionPelicula = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción no válida.");
            }
            
            switch (eleccionPelicula) {
            case 1:
                System.out.print("Ingrese el ID de la pelicula a eliminar: ");
                try {
                    int id = Integer.parseInt(sc.nextLine());
                    p.setId(id);
                    pDao.eliminar(p, p.getId(), null); // tu método eliminar interactivo ya maneja ID o Título
                } catch (NumberFormatException e) {
                    System.out.println("ID no valido.");
                }
                break;

            case 2:
                System.out.print("Ingrese el título de la pelicula a eliminar: ");
                p.setTitulo(sc.nextLine());
                pDao.eliminar(p, 0, p.getTitulo());
                break;
                
             default:
            	 System.out.println("Eleccion no valida");
            }
        	break;
        case 4:
        	 System.out.println("=== Eliminar registro de RESEÑA ===");
             System.out.print("Ingrese el ID de la reseña a eliminar: ");
             try {
                 int id = Integer.parseInt(sc.nextLine());
                 r.setId(id);
                 rDao.eliminar(r, r.getId());
             } catch (NumberFormatException e) {
                 System.out.println("ID no válido.");
             }
             break;

         default:
        	 System.out.println("Opcion no valida");
        	}
        
        sc.close();
    }
    
    private static void ejecutarListarUsuarios() throws SQLException {
	    Scanner sc = new Scanner(System.in);
	    UsuarioDAO usuarioDao = FactoryDAO.getUsarioDAO();
	    DatosPersonalesDAO dpDao = FactoryDAO.getDatosPersonalesDAO();
	    System.out.println("\n--- LISTADO DE USUARIOS ---");

	    List<Usuario> usuarios = usuarioDao.cargar();

	    if (usuarios.isEmpty()) {
	        System.out.println("No hay usuarios registrados en la base de datos.");
	        sc.close(); // cierra el scanner por si no llegara a haber usuarios registrados.
	        return;
	    }

	    // se convierte la lista a un Array para asi poder usar el Array.sort
	    Usuario[] arrayUsuarios = new Usuario[usuarios.size()];
	    int i = 0;
	    for (Usuario u : usuarios) {
	        arrayUsuarios[i] = u;
	        i++;
	    }

	    // se elige criterio de ordenación (email o nombre de usuario)
	    System.out.println("\nOrdenar por:");
	    System.out.println("1. Nombre de Usuario");
	    System.out.println("2. Email");
	    System.out.print("Elija una opción: ");
	    String opcion = sc.nextLine();

	    switch (opcion) {
	    case "1":
            Arrays.sort(arrayUsuarios, new comparadores.ComparadorNombreUsuario());
            System.out.println("\n--- USUARIOS ORDENADOS POR NOMBRE DE USUARIO ---");
            break;
        case "2":
            Arrays.sort(arrayUsuarios, new comparadores.ComparadorEmail());
            System.out.println("\n--- USUARIOS ORDENADOS POR EMAIL ---");
            break;
        default:
            System.out.println("Opción no válida. Mostrando sin ordenar.");
            break;
    }

    // se imprime usuarios con datos personales asociados
    for (Usuario u : arrayUsuarios) {
        DatosPersonales dp = dpDao.encontrarPorId(u.getIdDatosPersonales());
        System.out.println("---------------------------------------");
        System.out.println("ID Usuario: " + u.getId());
        System.out.println("Nombre de Usuario: " + u.getNombreUsuario());
        System.out.println("Email: " + u.getEmail());
        System.out.println("Contraseña: " + u.getContrasenia());
        if (dp != null) {
            System.out.println("Nombre: " + dp.getNombres());
            System.out.println("Apellido: " + dp.getApellido());
            System.out.println("DNI: " + dp.getDni());
        }
        
        sc.close(); 
    }
}
    
    private static void ejecutarListarPeliculas() throws SQLException {
        Scanner sc = new Scanner(System.in);
        PeliculaDAO peliculaDao = FactoryDAO.getPeliculaDAO();
        System.out.println("\t Listado de PELICULAS");

        List<Pelicula> peliculas = peliculaDao.listar();

        if (peliculas.isEmpty()) {
            System.out.println("No hay películas registradas en la base de datos.");
            sc.close();
            return;
        }

        // Convertimos la lista en un array para poder ordenar
        Pelicula[] arrayPeliculas = new Pelicula[peliculas.size()];
        peliculas.toArray(arrayPeliculas);

        // Se elige criterio de orden
        System.out.println("\n Ordenar por:");
        System.out.println("1. Título");
        System.out.println("2. Género");
        System.out.println("3. Duración");
        System.out.print("Elija una opción: ");
        String opcion = sc.nextLine();

        switch (opcion) {
            case "1":
                Arrays.sort(arrayPeliculas, new comparadores.ComparadorTitulo());
                System.out.println("PELICULAS ordenadas por titulo");
                break;
            case "2":
                Arrays.sort(arrayPeliculas, new comparadores.ComparadorGenero());
                System.out.println("\n PELÍCULAS ordenadas por genero");
                break;
            case "3":
                Arrays.sort(arrayPeliculas, new comparadores.ComparadorDuracion());
                System.out.println("\n PELÍCULAS ordenadas por duracion");
                break;
            default:
                System.out.println("Opcion no valida. Mostrando PELICULAS sin ordenar.");
                break;
        }

        // Imprimir los datos de cada película
        for (Pelicula p : arrayPeliculas) {
            p.imprimir();
        }

        sc.close();
    }
    
    private static void creacionDeTablasEnBD(Connection connection) throws SQLException
    {
    	Statement stmt;
    	stmt = connection.createStatement();
    	String sql=" CREATE TABLE IF NOT EXISTS DATOS_PERSONALES ("+
    	           "ID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+
    			   "NOMBRES TEXT(100) NOT NULL,"+
    	           "APELLIDO TEXT(100) NOT NULL,"+
    			   "DNI INTEGER NOT NULL"+
    	           ");";
    	
    	stmt.executeUpdate(sql);
    	sql=" CREATE TABLE IF NOT EXISTS PELICULA ("+
    	    "ID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+ 
    	    "GENERO TEXT(1) NOT NULL,"+
    	    "TITULO TEXT(100) NOT NULL,"+
    	    "RESUMEN TEXT(500),"+
    	    "DIRECTOR TEXT(100) NOT NULL,"+
    	    "DURACION REAL NOT NULL"+
    	    ");";
    	
    	stmt.executeUpdate(sql);
    	sql=" CREATE TABLE IF NOT EXISTS USUARIO ("+
    	    "ID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+
    		"NOMBRE_USUARIO TEXT NOT NULL,"+
    	    "EMAIL TEXT NOT NULL,"+
    		"CONTRASENIA TEXT NOT NULL, ID_DATOS_PERSONALES INTEGER NOT NULL,"+
    	    "CONSTRAINT USUARIO_DATOS_PERSONALES_FK FOREIGN KEY (ID) REFERENCES DATOS_PERSONALES(ID)"+
    		");";
    	
    	stmt.executeUpdate(sql);
    	sql=" CREATE TABLE IF NOT EXISTS RESENIA ("+
    	    "ID INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+
    		"CALIFICACION INTEGER NOT NULL,"+
    	    "COMENTARIO TEXT(500),"+
    		"APROBADO INTEGER DEFAULT (1) NOT NULL,"+
    	    "FECHA_HORA DATETIME NOT NULL,"+
    		"ID_USUARIO INTEGER NOT NULL,"+
    	    "ID_PELICULA INTEGER NOT NULL,"+
    		"CONSTRAINT RESENIA_USUARIO_FK FOREIGN KEY (ID_USUARIO) REFERENCES USUARIO(ID),"+
    	    "CONSTRAINT RESENIA_PELICULA_FK FOREIGN KEY (ID_PELICULA) REFERENCES PELICULA(ID)"+
    		");";
    	
    	stmt.executeUpdate(sql);
    	stmt.close();
    }
    
    // valida el email, con formato xxx@yyy
    private static boolean emailValido(String email) {
        if (email == null || email.isEmpty()) return false;

        boolean tieneArroba = false;
        int posArroba = -1;

        for (int i = 0; i < email.length(); i++) {
            char c = email.charAt(i);

            if (c == '@') {
                if (tieneArroba) return false; // esto es por si tiene mas de un arroba
                tieneArroba = true;
                posArroba = i;
            }
        }

        // antes y después del arroba tiene que haber algo, sino lo invalida
        if (!tieneArroba || posArroba == 0 || posArroba == email.length() - 1) {
            return false;
        }

        return true;
    }

    private static void ejecutarAprobacionResenia(Connection conn) throws SQLException {
        Scanner sc = new Scanner(System.in);

        ReseniaDAO dao = FactoryDAO.getReseniaDAO();

        // se muestra el listado de reseñas no aprobadas
        List<Resenia> pendientes = dao.listarNoAprobadas();

        if (pendientes.isEmpty()) {
            System.out.println("No hay reseñas pendientes de aprobación.");
            sc.close();
            return;
        }

        System.out.println("\nReseñas NO aprobadas:\n");
        int i = 1;
        for (Resenia r : pendientes) {
        	System.out.println(i + ". ID: " + r.getId() +
                    " | ID Película: " + r.getIdPelicula() +
                    " | ID Usuario: " + r.getIdUsuario() +
                    " | Calificación: " + r.getCalificacion() +
                    " | Comentario: " + r.getComentario());
            i++;
        }

        // se solicita el número de reseña no aprobada a seleccionar para aprobar
        Resenia seleccionada = null;
        while (seleccionada == null) {
            System.out.print("\nIngrese el número de la reseña que desea aprobar: ");
            try {
                int opcion = Integer.parseInt(sc.nextLine());
                if (opcion >= 1 && opcion <= pendientes.size()) {
                    seleccionada = pendientes.get(opcion - 1);
                } else {
                    System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }

        // se muestra todo de la reseña
        System.out.println("\n--- Detalle de la reseña seleccionada ---");
        System.out.println("ID Película: " + seleccionada.getIdPelicula());
        System.out.println("ID Usuario: " + seleccionada.getIdUsuario());
        System.out.println("Calificación: " + seleccionada.getCalificacion());
        System.out.println("Comentario: " + seleccionada.getComentario());
        System.out.println("-----------------------------------------");


        // se confirma la aprobación
        System.out.print("\n¿Desea aprobar esta reseña? (S/N): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("S")) {
            dao.aprobarResenia(seleccionada.getId());
            System.out.println("\n Reseña aprobada correctamente.");
        } else {
            System.out.println("\n Operación cancelada. No se aprobó la reseña.");
        }
        sc.close();
    }
}