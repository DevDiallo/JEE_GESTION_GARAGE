package com.Garage.DAO;
import java.net.Authenticator.RequestorType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Garage.Modele.*; 

public class VoitureDAO { 
	
	ConnexionDB connexion = new ConnexionDB() ; 
	public VoitureDAO() {
		// Pas de constructeur 
	}
	//Ajouter une voiture 
	public Boolean Ajouter(Voitures v) {
		
		String sql = "INSERT INTO Voitures (Immatriculation , Marque , Modele , Etat) "
					+ " VALUES (? , ? , ? , ?) " ; 
		try(Connection connection = connexion.getConnection() ; 
			PreparedStatement pstmt = connection.prepareStatement(sql)) {
			pstmt.setString(1, v.getImmatriculation());
			pstmt.setString(2, v.getMarque());
			pstmt.setString(3, v.getModele());
			pstmt.setString(4, v.getEtat());
			
			int ligneAjoute = pstmt.executeUpdate() ; 
			System.out.println("Livres ajoutés : " + ligneAjoute) ; 
			return true ; 
		} catch (SQLException e) {
			// TODO: handle exception
			System.out.println("Erreur connexion : " + e.getMessage()) ; 
			return false ; 
		}
	}
	// Modifier une voiture
	public boolean Modifier(Voitures v) {
		String sql = " UPDATE Voitures SET Marque=? , Modele=? , Etat=? WHERE Immatriculation=? " ;
		try(Connection connection = connexion.getConnection() ; 
			PreparedStatement pstmt = connection.prepareStatement(sql)) {
			pstmt.setString(1, v.getMarque());
			pstmt.setString(2, v.getModele());
			pstmt.setString(3, v.getEtat());
			pstmt.setString(4, v.getImmatriculation());
			
			int ligneMAJ = pstmt.executeUpdate() ; 
			System.out.println("Livres Mis à jours : " + ligneMAJ) ; 
			return true ; 
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur : " + e.getMessage());
			return false ;
		}
	}
	// Supprimer une voiture 
	public Boolean Supprimer(String Immatricul) {
		String sql = "DELETE FROM Voitures WHERE Immatriculation=?" ; 
		try(Connection connection = connexion.getConnection() ; 
			PreparedStatement pstmt = connection.prepareStatement(sql)) {
			pstmt.setString(1, Immatricul);
			
			int ligneSupprime = pstmt.executeUpdate() ; 
			System.out.println("Livres Supprimé : " + ligneSupprime) ; 
			return true ; 
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur : " + e.getMessage()); 
			return false ; 
		}
	}
	// Rechercher une voiture 
	public Voitures Rechercher(String immatriculation) {
		Voitures voit = null ; 
		String marque  ; 
		String modele ; 
		String etat ; 
		String sql = "SELECT * FROM Voitures WHERE Immatriculation LIKE ? " ; 
		try(Connection connection = connexion.getConnection() ; 
			PreparedStatement pstmt = connection.prepareStatement(sql)) {
			pstmt.setString(1, immatriculation);
			
			try(ResultSet rs = pstmt.executeQuery()) {
				if(rs.next()) {
					marque = rs.getString("Marque") ; 
					modele = rs.getString("Modele") ; 
					etat = rs.getString("Etat") ; 
					
					voit = new Voitures(immatriculation , marque , modele , etat) ; 
				} else {
					System.out.println("La voiture rechercher n'existe pas dans la BD") ; 
				}
			} 
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur lors de la recherche : " + e.getMessage()) ; 
		}
		return voit ; 
	}
	// Recuperer toutes les voitures 
	public List<Voitures> Recuperer_Voitures() {
		List<Voitures> voitures = new ArrayList<>() ; 
		String sql = "SELECT * FROM Voitures " ; 
		try(Connection connection = connexion.getConnection() ; 
			PreparedStatement pstmt = connection.prepareStatement(sql)) {
			
			try(ResultSet rs = pstmt.executeQuery()) {
				while(rs.next()) {
					Voitures v = new Voitures(rs.getString("immatriculation") ,
							rs.getString("Marque") ,
							rs.getString("Modele") ,
							rs.getString("Etat") ) ; 
					voitures.add(v) ; 
				}
			} 
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur lors de la recherche : " + e.getMessage()) ; 
		} 
		return voitures ; 
	}
	

}
