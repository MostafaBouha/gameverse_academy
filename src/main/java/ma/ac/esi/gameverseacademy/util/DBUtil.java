package ma.ac.esi.gameverseacademy.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL =
            "jdbc:postgresql://dpg-d6mq06f5r7bs73cjpo8g-a.frankfurt-postgres.render.com:5432/gameverseacademy";
    private static final String USER = "gameverseacademy_user";
    private static final String PASSWORD = "I6vhcebz8OGylURc53VP9qSfalFDmPZG";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver not found", e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion à la base de données PostgreSQL !");
            e.printStackTrace();
        }
        return null;
    }
}