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
 * Servlet implementation class Supprimer
 */
@WebServlet("/supprimer")
public class Supprimer extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Supprimer() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("Supprimer_Voiture.jsp").forward(request, response) ; 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String immatriculation_suppri = request.getParameter("immat_suppri") ;
		String message = null ; 
		try {
			VoitureDAO voitureDAO = new VoitureDAO() ; 
			Voitures voiture = voitureDAO.Rechercher(immatriculation_suppri) ;
			 
			if(voiture != null && voitureDAO.Supprimer(voiture.getImmatriculation())) {
				message = "La voiture est supprimé avec succés" ; 
			} else {
				message ="! Attention la voiture n'a pas pu etre supprimé !" ; 
			}
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur lors de la Suppression : " + e.getMessage()) ; 
		}
		request.setAttribute("message" , message) ; 
		request.getRequestDispatcher("Supprimer_Voiture.jsp").forward(request, response) ; 
		
	}

}
