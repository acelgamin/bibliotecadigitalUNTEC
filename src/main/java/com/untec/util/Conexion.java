package com.untec.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Connection con = null;
    // La base de datos se guardará en tu carpeta de usuario
    private static final String URL = "jdbc:h2:~/biblioteca_db;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        if (con == null || con.isClosed()) {
            try {
                // Cargamos el driver de H2 que importamos antes
                Class.forName("org.h2.Driver");
                con = DriverManager.getConnection(URL, USER, PASS);
            } catch (ClassNotFoundException e) {
                System.out.println("Error: No se encontró el driver de H2");
                e.printStackTrace();
            }
        }
        return con;
    }
}
