<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Biblioteca UNTEC - Inicio</title>
<style>
    body { font-family: sans-serif; padding: 20px; background-color: #f8f9fa; }
    .header { background: #007bff; color: white; padding: 15px; border-radius: 5px; display: flex; justify-content: space-between; }
    .content { margin-top: 20px; background: white; padding: 20px; border-radius: 5px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
</style>
</head>
<body>

<div class="header">
    <span>Bienvenido, <strong>${usuarioLogueado}</strong></span>
    <a href="index.jsp" style="color: white;">Cerrar Sesión</a>
</div>

<div class="content">
    <h2>Catálogo de Libros - Biblioteca UNTEC</h2>
    <p>Aquí aparecerá la lista de libros desde la base de datos de Oracle próximamente.</p>
    
    <table border="1" style="width: 100%; border-collapse: collapse; text-align: left;">
    <tr style="background-color: #eee;">
        <th>ID</th>
        <th>Título</th>
        <th>Autor</th>
        <th>Disponibilidad</th>
    </tr>
    <c:forEach var="libro" items="${listaLibros}">
        <tr>
            <td>${libro.id}</td>
            <td>${libro.titulo}</td>
            <td>${libro.autor}</td>
            <td>${libro.disponibilidad}</td>
        </tr>
    </c:forEach>
</table>
    
</div>

</body>
</html>
