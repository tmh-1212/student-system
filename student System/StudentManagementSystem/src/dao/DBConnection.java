package dao;

import config.DBConfig;
import java.sql.*;
import java.util.logging.Logger;

public final class DBConnection {
    private static final Logger LOG = Logger.getLogger(DBConnection.class.getName());
    private static Connection connection;

    public static synchronized Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DBConfig.getUrl(), DBConfig.getUser(), DBConfig.getPassword());
                LOG.info("Database connection established.");
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC Driver not found.", e);
            }
        }
        return connection;
    }

    public static synchronized void closeConnection() {
        try { if (connection != null && !connection.isClosed()) connection.close(); }
        catch (SQLException e) { LOG.warning("Error closing: " + e.getMessage()); }
    }

    private DBConnection() {}
}
