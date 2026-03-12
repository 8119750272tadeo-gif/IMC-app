<%-- 
    Document   : resultadoIMC
    Created on : 11 mar 2026, 7:59:39 p.m.
    Author     : 81197
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado IMC</title>
</head>
<body>

<h1>Resultado del IMC</h1>

<p>Peso: ${peso}</p>
<p>Estatura: ${estatura}</p>
<p>IMC: ${imc}</p>
<p>Clasificación: ${clasificacion}</p>

<a href="calcularIMC.jsp">Nuevo cálculo</a>
<br><br>
<a href="historial.jsp">Ver historial</a>

</body>
</html>