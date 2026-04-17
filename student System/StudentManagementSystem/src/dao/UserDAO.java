package dao;

import model.UserRole;
import java.sql.*;
import java.util.logging.Logger;

public class UserDAO {
    private static final Logger LOG = Logger.getLogger(UserDAO.class.getName());

    public UserRole authenticate(String username, String password) {
        String sql = "SELECT role FROM users WHERE username=? AND password=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new UserRole(username, rs.getString("role"));
        } catch (SQLException e) {
            LOG.severe("authenticate failed: " + e.getMessage());
        }
        return null;
    }
}
