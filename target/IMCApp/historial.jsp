<%-- 
    Document   : historial
    Created on : 11 mar 2026, 8:31:28 p.m.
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
    <title>Historial IMC</title>
</head>
<body>

<h1>Historial de IMC</h1>

<p>Usuario: <%= usuario.getNombreCompleto() %></p>

<table border="1">
    <thead>
        <tr>
            <th>Fecha</th>
            <th>Peso</th>
            <th>IMC</th>
            <th>Clasificación</th>
        </tr>
    </thead>
    <tbody id="tablaHistorial">
    </tbody>
</table>

<br>
<a href="calcularIMC.jsp">Volver</a>

<script>
    fetch('api/historial')
        .then(response => response.json())
        .then(data => {
            let tabla = document.getElementById("tablaHistorial");

            data.forEach(item => {
                let fila = "<tr>"
                        + "<td>" + item.fecha + "</td>"
                        + "<td>" + item.peso + "</td>"
                        + "<td>" + item.imc + "</td>"
                        + "<td>" + item.clasificacion + "</td>"
                        + "</tr>";

                tabla.innerHTML += fila;
            });
        })
        .catch(error => console.error("Error:", error));
</script>

</body>
</html>