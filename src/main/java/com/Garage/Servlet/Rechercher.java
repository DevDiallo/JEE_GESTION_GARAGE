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
 * Servlet implementation class Rechercher
 */
@WebServlet("/rechercher")
public class Rechercher extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Rechercher() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String immatriculation_recher = request.getParameter("immat_recher") ; 
		
		VoitureDAO voitureDAO = new VoitureDAO() ; 
		Voitures voiture = voitureDAO.Rechercher(immatriculation_recher) ; 
		
		String message = null ; 
		// 2. Mettre la voiture trouve dans la requete 
		
		// 3. Forward vers la JSP
		try {
			if(voiture != null) {
				message ="La voiture trouvé avec succés " ; 
				
			} else {
				message = "! Attention cette voiture n'existe pas " ; 
			}
			request.setAttribute("message", message) ; 
			request.setAttribute("voiture", voiture);
			request.getRequestDispatcher("/Rechercher_Voiture.jsp")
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
		//doGet(request, response);
	}

}
