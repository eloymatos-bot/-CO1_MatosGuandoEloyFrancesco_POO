package vallegrande.edu.pe.valletech.model;

import vallegrande.edu.pe.valletech.model.Usuario;
import vallegrande.edu.pe.valletech.model.ConexionDB;
import java.sql.*;

public class UsuarioDAO {

    public Usuario login(String username, String password) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ? AND activo = 1";
        try {
            PreparedStatement ps = ConexionDB.getConexion().prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("nombre")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error en login: " + e.getMessage());
        }
        return null;
    }
}
