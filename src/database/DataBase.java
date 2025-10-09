package database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DataBase {

    private static Connection con = null;

    public static Connection getConnection() {

        if (con == null) {
            try {
                Properties prop = loadProperties();
                String url = prop.getProperty("dburl");
                con = DriverManager.getConnection(url, prop);
            }
            catch (SQLException e) {
                throw new DataBaseException(e.getMessage());
            }
        }
        return con;
    }

    public static void closeConnection() {

        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                throw new DataBaseException(e.getMessage());
            }
        }

    }

    public static Properties loadProperties() {

        Properties prop = new Properties();

        try (InputStream inputStream = DataBase.class.getResourceAsStream("/Database.properties")) {

            if (inputStream == null) {
                throw new DataBaseException("Error: 'Database.properties' file not found.");
            }

            prop.load(inputStream);
            return prop;

        }
        catch (IOException e) {
            throw new DataBaseException(e.getMessage());
        }
    }

    public static void closeStatement(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            }
            catch (SQLException e) {
                throw new DataBaseException(e.getMessage());
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if  (rs != null) {
            try {
                rs.close();
            }
            catch (SQLException e) {
                throw new DataBaseException(e.getMessage());
            }
        }
    }

}
