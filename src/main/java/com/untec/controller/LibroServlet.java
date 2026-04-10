package com.untec.controller;

import java.io.IOException;
import java.util.List;

import com.untec.dao.LibroDAO;
import com.untec.model.Libro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LibroServlet")
public class LibroServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		LibroDAO dao = new LibroDAO();
		List<Libro> lista = dao.listarTodos();
		
		// Guardamos la lista para que el JSP la vea
		request.setAttribute("listaLibros", lista);
		
		// Vamos a la página principal
		request.getRequestDispatcher("principal.jsp").forward(request, response);
	}
}

