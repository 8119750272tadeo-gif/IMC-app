package com.imc.rest;

import com.imc.dao.MedicionIMCDAO;
import com.imc.model.MedicionIMC;
import com.imc.model.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/api/historial")
public class HistorialRestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("usuario") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "No autorizado");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuario");

        MedicionIMCDAO dao = new MedicionIMCDAO();
        List<MedicionIMC> historial = dao.obtenerHistorialPorUsuario(usuario.getIdUsuario());

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.print("[");
        for (int i = 0; i < historial.size(); i++) {
            MedicionIMC m = historial.get(i);

            out.print("{");
            out.print("\"fecha\":\"" + m.getFecha() + "\",");
            out.print("\"peso\":" + m.getPeso() + ",");
            out.print("\"imc\":" + m.getImc() + ",");
            out.print("\"clasificacion\":\"" + m.getClasificacion() + "\"");
            out.print("}");

            if (i < historial.size() - 1) {
                out.print(",");
            }
        }
        out.print("]");
    }
}