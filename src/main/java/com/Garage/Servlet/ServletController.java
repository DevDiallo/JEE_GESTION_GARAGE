package com.Garage.Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Garage.DAO.ConnexionDB;
import com.Garage.DAO.VoitureDAO;
import com.Garage.Modele.Voitures;



/**
 * Servlet implementation class Servlet
 */
@WebServlet(name = "ServletController", urlPatterns = { "/Controller" })
public class ServletController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String btn_recuperer = request.getParameter("btn-recup") ; 
		String btn_rechercher = request.getParameter("btn-recher") ; 
		if ("rechercher".equals(btn_rechercher)) {
			getServletContext().getRequestDispatcher("/rechercher").forward(request, response) ;
			return ; 
		} 
		if("recuperer".equals(btn_recuperer)) {
			getServletContext().getRequestDispatcher("/recuperer_Voitures").forward(request, response);  
			return ; 
		}
		
	        // Sinon, on affiche la page Vue.jsp (sans liste)
	    request.getRequestDispatcher("/Vue.jsp").forward(request, response);
	   
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Ajouter une voiture
		String btn_ajouter = request.getParameter("btn-ajou") ; 
		if("Ajouter".equals(btn_ajouter)) {
			getServletContext().getRequestDispatcher("/ajouter").forward(request, response); 
			
		}
		 
		//modifier une voiture 
		String btn_modifier = request.getParameter("btn-modif") ; 
		if("Modifier".equals(btn_modifier)) {
			getServletContext().getRequestDispatcher("/modifier").forward(request, response);  
			
		}
		
		
		// Supprimer une voiture 
		String btn_supprimer = request.getParameter("btn-suppri") ; 
		if("Supprimer".equals(btn_supprimer)) {
			getServletContext().getRequestDispatcher("/supprimer").forward(request, response); 

		}
		
		//doGet(request, response);
		
	}
	
	

}
