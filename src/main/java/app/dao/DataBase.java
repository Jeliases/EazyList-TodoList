package app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBase {
	
	private static final String URL  ="jdbc:mysql://127.0.0.1:3306/BD_GestionTareas";
	private static final String USER ="root";
	private static final String PASS ="1234";
	
	
	
	
	
	public static Connection getConexion() {
     Connection conexion = null;
	
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		conexion = DriverManager.getConnection(URL,USER,PASS);
	} 
	catch (SQLException|ClassNotFoundException e) {
	  e.printStackTrace();
	}
	return conexion;
	
	}

}
