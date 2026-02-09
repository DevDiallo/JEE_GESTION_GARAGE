package com.Garage.Modele;

public class Voitures {
	// Attributs 
	private String Immatriculation ; 
	private String Marque ; 
	private String Modele ; 
	private String Etat ; 
	
	public Voitures(String imma , String Mar , String Mod , String Et) {
		this.Immatriculation = imma ; 
		this.Marque = Mar ; 
		this.Modele = Mod ; 
		this.Etat = Et ; 
	}
	
	//getteurs et setteurs 
	public String getImmatriculation() {
		return this.Immatriculation ; 
	}
	public String getMarque() {
		return this.Marque ;
	}
	public String getModele() {
		return this.Modele ; 
	}
	public String getEtat() {
		return this.Etat ; 
	}
	
	
}
