package com.imc.dao;

import com.imc.model.Usuario;
import com.imc.util.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre_completo, nombre_usuario, edad, sexo, estatura, contrasena) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombreCompleto());
            ps.setString(2, usuario.getNombreUsuario());
            ps.setInt(3, usuario.getEdad());
            ps.setString(4, usuario.getSexo());
            ps.setDouble(5, usuario.getEstatura());
            ps.setString(6, usuario.getContrasena());

            int filas = ps.executeUpdate();
            System.out.println("Filas insertadas: " + filas);
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error SQL al registrar usuario:");
            System.out.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.out.println("Error general al registrar usuario:");
            e.printStackTrace();
            return false;
        }
    }

    public com.imc.model.Usuario validarLogin(String nombreUsuario, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario=? AND contrasena=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombreUsuario);
            ps.setString(2, contrasena);

            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                com.imc.model.Usuario usuario = new com.imc.model.Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombreCompleto(rs.getString("nombre_completo"));
                usuario.setNombreUsuario(rs.getString("nombre_usuario"));
                usuario.setEdad(rs.getInt("edad"));
                usuario.setSexo(rs.getString("sexo"));
                usuario.setEstatura(rs.getDouble("estatura"));
                usuario.setContrasena(rs.getString("contrasena"));
                return usuario;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}