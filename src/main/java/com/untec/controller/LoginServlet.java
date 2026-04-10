package com.untec.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Obtener los datos del formulario
		String user = request.getParameter("usuario");
		String pass = request.getParameter("password");

		// 2. Validación de prueba (En la Lección 4 usaremos la Base de Datos)
		if ("admin".equals(user) && "1234".equals(pass)) {
			// Si es correcto, creamos una sesión (Requerimiento de la tarea)
			HttpSession session = request.getSession();
			session.setAttribute("usuarioLogueado", user);
			
			// Redirigir a una página de bienvenida (que crearemos después)
			response.sendRedirect("LibroServlet");
		} else {
			// Si es incorrecto, volver al login con un mensaje
			response.sendRedirect("index.jsp?error=1");
		}
	}
}

