package com.Garage.Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Garage.DAO.VoitureDAO;
import com.Garage.Modele.Voitures;

/**
 * Servlet implementation class Ajouter
 */
@WebServlet("/ajouter")
public class Ajouter extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Ajouter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// TODO Auto-generated method stub
		
		request.getRequestDispatcher("Ajouter_Voiture.jsp").forward(request, response) ;
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String immatriculation_ajou = request.getParameter("immat_ajou") ; 
		String marque_ajou = request.getParameter("mar_ajou") ; 
		String modele_ajou = request.getParameter("mod_ajou") ;
		String etat_ajou = request.getParameter("et_ajou") ;
		
		String message = null ; 
		/*
		if(immatriculation_ajou == null) immatriculation_ajou ="" ; 
		if(marque_ajou == null) marque_ajou ="" ;
		if(modele_ajou == null) modele_ajou ="" ;
		if(etat_ajou == null) etat_ajou ="" ;
		*/
		try {
			Voitures voiture = new Voitures(immatriculation_ajou , marque_ajou , modele_ajou , etat_ajou) ; 
			VoitureDAO voitureDAO = new VoitureDAO() ; 
			if(voitureDAO.Ajouter(voiture)){
				message = "Voiture ajoutée avec succès !" ; // à envoyer à user comme alerte
			} else {
				message = "Attention Erreur d'ajout !" ; // à envoyer à user comme alerte
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur : " + e.getMessage()) ; 
		}
		request.setAttribute("message", message);
		request.getRequestDispatcher("Ajouter_Voiture.jsp").forward(request, response) ;
		//
	}

}
