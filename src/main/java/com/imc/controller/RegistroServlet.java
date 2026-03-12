
/**
 *
 * @author 81197
 */
package com.imc.controller;

import com.imc.dao.UsuarioDAO;
import com.imc.model.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse; 

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombreCompleto = request.getParameter("nombreCompleto");
        String nombreUsuario = request.getParameter("nombreUsuario");
        int edad = Integer.parseInt(request.getParameter("edad"));
        String sexo = request.getParameter("sexo");
        double estatura = Double.parseDouble(request.getParameter("estatura"));
        String contrasena = request.getParameter("contrasena");

        if (edad < 15) {
            request.setAttribute("mensaje", "La edad debe ser 15 o mayor.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        if (estatura < 1.0 || estatura > 2.5) {
            request.setAttribute("mensaje", "La estatura debe estar entre 1.0 y 2.5 metros.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(nombreCompleto);
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setEdad(edad);
        usuario.setSexo(sexo);
        usuario.setEstatura(estatura);
        usuario.setContrasena(contrasena);

        UsuarioDAO dao = new UsuarioDAO();
        boolean registrado = dao.registrarUsuario(usuario);

        if (registrado) {
        response.sendRedirect("login.jsp");
        } else {
    request.setAttribute("mensaje", "No se pudo registrar el usuario. Verifica si el nombre de usuario ya existe.");
    request.getRequestDispatcher("registro.jsp").forward(request, response);
}
    }
}