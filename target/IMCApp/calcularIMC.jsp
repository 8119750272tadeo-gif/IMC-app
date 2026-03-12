<%-- 
    Document   : calcularIMC
    Created on : 11 mar 2026, 7:57:15 p.m.
    Author     : 81197
--%>

<%@page import="com.imc.model.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Calcular IMC</title>
</head>
<body>

<h1>Calcular IMC</h1>

<p>Bienvenido: <%= usuario.getNombreCompleto() %></p>
<p>Estatura registrada: <%= usuario.getEstatura() %> m</p>

<form action="IMCServlet" method="post">
    <label>Peso:</label>
    <input type="number" step="0.01" name="peso" required>
    <br><br>

    <button type="submit">Calcular IMC</button>
</form>

<p style="color:red;">${mensaje}</p>

<a href="historial.jsp">Ver historial</a>

</body>
</html>
