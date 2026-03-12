package com.imc.util;

import java.sql.Connection;

public class prueba {
    public static void main(String[] args) {
        try {
            Connection conn = ConexionDB.getConnection();
            if (conn != null) {
                System.out.println("Conexion exitosa");
            }
        } catch (Exception e) {
            System.out.println("Error de conexion");
            e.printStackTrace();
        }
    }
}
