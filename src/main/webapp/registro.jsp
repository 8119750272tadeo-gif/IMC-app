<%-- 
    Document   : registro
    Created on : 11 mar 2026, 5:17:13 p.m.
    Author     : 81197
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registro</title>
</head>
<body>
    <h1>Registro de usuario</h1>

    <form action="RegistroServlet" method="post">
        <label>Nombre completo:</label>
        <input type="text" name="nombreCompleto" required><br><br>

        <label>Nombre de usuario:</label>
        <input type="text" name="nombreUsuario" required><br><br>

        <label>Edad:</label>
        <input type="number" name="edad" required><br><br>

        <label>Sexo:</label>
        <input type="text" name="sexo" required><br><br>

        <label>Estatura:</label>
        <input type="number" step="0.01" name="estatura" required><br><br>

        <label>Contraseña:</label>
        <input type="password" name="contrasena" required><br><br>

        <button type="submit">Registrarse</button>
    </form>

    <p style="color:red;">${mensaje}</p>

    <a href="login.jsp">Ir a login</a>
</body>
</html>