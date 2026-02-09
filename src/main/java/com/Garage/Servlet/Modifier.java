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
 * Servlet implementation class Modifier
 */
@WebServlet("/modifier")
public class Modifier extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Modifier() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("Modifier_Voiture.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String immatriculation_modif = request.getParameter("immat_modif") ; 
		String marque_modif = request.getParameter("mar_modif") ; 
		String modele_modif = request.getParameter("mod_modif") ;
		String etat_modif = request.getParameter("et_modif") ;
		
		String message = null ; 
		
		try {
			Voitures voiture = new Voitures(immatriculation_modif, marque_modif , modele_modif , etat_modif) ; 
			VoitureDAO voitureDAO = new VoitureDAO() ; 
		
			if(voitureDAO.Modifier(voiture) && voitureDAO.Rechercher(immatriculation_modif)!= null) {
				message ="Voiture modifer avec succées " ; 
			} else {
				message ="Attention La voiture n'est pas modifié " ; 
			}
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Erreur : " + e.getMessage()) ; 
		}
		request.setAttribute("message", message) ; 
		request.getRequestDispatcher("Modifier_Voiture.jsp").forward(request, response);
	}

}
