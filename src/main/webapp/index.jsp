<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Biblioteca UNTEC - Login</title>
<style>
    body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #e9ecef; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
    .login-card { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); width: 300px; }
    h2 { text-align: center; color: #333; }
    input { width: 100%; padding: 10px; margin: 10px 0; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
    button { width: 100%; padding: 10px; background-color: #007bff; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
    button:hover { background-color: #0056b3; }
</style>
</head>
<body>

<div class="login-card">
    <h2>Biblioteca UNTEC</h2>
    <form action="LoginServlet" method="post">
        <label>Usuario:</label>
        <input type="text" name="usuario" placeholder="Ej: admin" required>
        
        <label>Contraseña:</label>
        <input type="password" name="password" placeholder="••••••••" required>
        
        <button type="submit">Entrar</button>
    </form>
</div>

</body>
</html>
