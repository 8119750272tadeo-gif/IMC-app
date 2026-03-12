package com.imc.dao;

import com.imc.model.MedicionIMC;
import com.imc.util.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MedicionIMCDAO {

    public boolean guardarMedicion(MedicionIMC medicion) {

        String sql = "INSERT INTO mediciones_imc (id_usuario, peso, imc, clasificacion, fecha) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, medicion.getIdUsuario());
            ps.setDouble(2, medicion.getPeso());
            ps.setDouble(3, medicion.getImc());
            ps.setString(4, medicion.getClasificacion());
            ps.setString(5, medicion.getFecha());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<MedicionIMC> obtenerHistorialPorUsuario(int idUsuario) {

        List<MedicionIMC> lista = new ArrayList<>();

        String sql = "SELECT * FROM mediciones_imc WHERE id_usuario=? ORDER BY fecha DESC";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MedicionIMC medicion = new MedicionIMC();

                medicion.setIdMedicion(rs.getInt("id_medicion"));
                medicion.setIdUsuario(rs.getInt("id_usuario"));
                medicion.setPeso(rs.getDouble("peso"));
                medicion.setImc(rs.getDouble("imc"));
                medicion.setClasificacion(rs.getString("clasificacion"));
                medicion.setFecha(rs.getString("fecha"));

                lista.add(medicion);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}