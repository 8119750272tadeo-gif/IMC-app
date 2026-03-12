<%-- 
    Document   : login
    Created on : 11 mar 2026, 7:52:46 p.m.
    Author     : 81197
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h1>Iniciar sesión</h1>

<form action="LoginServlet" method="post">
    <label>Usuario:</label>
    <input type="text" name="nombreUsuario" required>
    <br><br>

    <label>Contraseña:</label>
    <input type="password" name="contrasena" required>
    <br><br>

    <button type="submit">Entrar</button>
</form>

<p style="color:red;">${mensaje}</p>

<a href="registro.jsp">Crear cuenta</a>

</body>
</html>