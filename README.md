# IMCApp

Es una aplicación web desarrollada en Java para el cálculo del Índice de Masa Corporal (IMC).  
El sistema permite registrar usuarios, iniciar sesión, calcular el IMC y consultar el historial de mediciones almacenadas en una base de datos MySQL.

## Tecnologías utilizadas

- Java
- Servlets
- JSP
- Maven
- MySQL
- GlassFish Server
- NetBeans IDE

## Arquitectura del sistema

La aplicación sigue una arquitectura basada en MVC.

### Modelo
Clases:

- Usuario
- MedicionIMC

### DAO
Clases encargadas del acceso a datos:

- UsuarioDAO
- MedicionIMCDAO

### Controladores (Servlets)

- RegistroServlet
- LoginServlet
- IMCServlet
- HistorialRestServlet

### Vista (JSP)

- registro.jsp
- login.jsp
- calcularIMC.jsp
- resultadoIMC.jsp
- historial.jsp

## Funcionalidades principales

- Registro de usuarios
- Inicio de sesión
- Cálculo del Índice de Masa Corporal
- Clasificación del IMC
- Almacenamiento de mediciones
- Consulta del historial de mediciones
- Servicio REST para obtener el historial en formato JSON

## Base de datos

El sistema utiliza una base de datos llamada:
imc_app
El sistema incluye un servicio REST que permite consultar el historial de mediciones.

## Uso del sistema

1. Registrar un nuevo usuario.
2. Iniciar sesión con el usuario registrado.
3. Ingresar el peso para calcular el IMC.
4. Visualizar el resultado del cálculo.
5. Consultar el historial de mediciones realizadas.

## Autor

Tadeo Jesus Cortez Castillo 
