package com.untec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.untec.model.Libro;
import com.untec.util.Conexion;

public class LibroDAO {
    
    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        // Aseguramos que la tabla exista antes de consultar
        inicializarBaseDeDatos();
        
        String sql = "SELECT * FROM LIBROS";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Libro libro = new Libro();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setDisponibilidad(rs.getString("disponibilidad"));
                lista.add(libro);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private void inicializarBaseDeDatos() {
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement()) {
            // Crea la tabla si no existe
            st.execute("CREATE TABLE IF NOT EXISTS LIBROS (id INT PRIMARY KEY, titulo VARCHAR(100), autor VARCHAR(100), disponibilidad VARCHAR(20))");
            
            // Insertamos datos solo si la tabla está vacía
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM LIBROS");
            if (rs.next() && rs.getInt(1) == 0) {
                st.execute("INSERT INTO LIBROS VALUES (1, 'Java Web Master', 'UNTEC', 'Disponible')");
                st.execute("INSERT INTO LIBROS VALUES (2, 'Patrones de Diseño', 'E. Gamma', 'Prestado')");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
