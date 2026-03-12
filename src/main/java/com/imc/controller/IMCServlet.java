
/**
 *
 * @author 81197
 */
package com.imc.controller;

import com.imc.dao.MedicionIMCDAO;
import com.imc.model.MedicionIMC;
import com.imc.model.Usuario;
import com.imc.service.IMCService;
import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/IMCServlet")
public class IMCServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");
        double peso = Double.parseDouble(request.getParameter("peso"));

        IMCService service = new IMCService();

        if (!service.validarPeso(peso)) {
            request.setAttribute("mensaje", "El peso debe ser mayor que cero.");
            request.getRequestDispatcher("calcularIMC.jsp").forward(request, response);
            return;
        }

        double imc = service.calcularIMC(peso, usuario.getEstatura());
        String clasificacion = service.clasificarIMC(imc);

        MedicionIMC medicion = new MedicionIMC();
        medicion.setIdUsuario(usuario.getIdUsuario());
        medicion.setPeso(peso);
        medicion.setImc(imc);
        medicion.setClasificacion(clasificacion);
        medicion.setFecha(LocalDate.now().toString());

        MedicionIMCDAO dao = new MedicionIMCDAO();
        dao.guardarMedicion(medicion);

        request.setAttribute("peso", peso);
        request.setAttribute("estatura", usuario.getEstatura());
        request.setAttribute("imc", imc);
        request.setAttribute("clasificacion", clasificacion);

        request.getRequestDispatcher("resultadoIMC.jsp").forward(request, response);
    }
}
  