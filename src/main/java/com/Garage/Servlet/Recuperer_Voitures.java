package com.Garage.Servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Garage.DAO.VoitureDAO;
import com.Garage.Modele.Voitures;

/**
 * Servlet implementation class Recuperer_Voitures
 */
@WebServlet("/recuperer_Voitures")
public class Recuperer_Voitures extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Recuperer_Voitures() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// le message à envoyer
		String message = null ; 
		// 1. Récupérer la liste des voitures
		
		VoitureDAO voitureDAO = new VoitureDAO() ; 
		List<Voitures> voitures = voitureDAO.Recuperer_Voitures() ; 
		
		
		try {
			if(voitures.isEmpty()) {
				message = "! Attention il n'existe aucune voiture dans la BD" ; 
			} else {
				message = "Bravo il existe bien des voitures dans la BD" ; 
			}
			request.setAttribute("message", message) ; 
			// 2. Mettre la liste dans la requête
			request.setAttribute("voitures", voitures);
			// 3. Forward vers la JSP
			request.getRequestDispatcher("/Recuperer_Voitures.jsp")
	        .forward(request, response);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur : " + e.getMessage());
		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}

}
