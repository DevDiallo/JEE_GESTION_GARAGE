package com.Garage.DAO ; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {
	private final static String URL = "jdbc:sqlserver://localhost:1433;databaseName=garage_db;encrypt=true;trustServerCertificate=true" ; 
	private final static String USERNAME = "sa" ; 
	private final static String PASSWORD = "Password123" ; 
	private static Connection conex = null ; 
	// Etablire la connexion 
	public static Connection getConnection() {

		try {
			
			try {
				Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver") ;
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(conex == null || conex.isClosed()) {
				
				conex = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				System.out.println("Connexion SQL Server ouverte !");
			}
		} catch (SQLException e) {
			// TODO: handle exception
			System.out.println("Erreur conexion : " + e.getMessage()) ;
		}
		return conex ; 
    }
	
	// fermer la connexion 
	public static void fermerConnection(Connection co) {
		try {
			if (co != null) {
				co.close();
				System.out.println("Connexion fermé") ; 
				conex = null ; 
			} else {
				System.out.println("La connexion est deja à priori fermé") ; 
			}
		} catch (SQLException e) {
			// TODO: handle exception
			System.err.println("Erreur fermeture : " + e.getMessage());
		}
	}
	
}
