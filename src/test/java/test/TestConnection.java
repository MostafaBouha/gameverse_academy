package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
    public static void main(String[] args) {
        // Configuration - À MODIFIER selon votre configuration
        String url = "jdbc:mysql://localhost:3306/gameverse_academy";
        String user = "root";
        String password = "azerty12345"; // Mettez votre mot de passe si vous en avez un
        
        System.out.println("=== TEST DE CONNEXION ===\n");
        
        try {
            // 1. Charger le driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver chargé");
            
            // 2. Se connecter
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connecté à: " + conn.getCatalog());
            
            // 3. Lire les mods
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id, title, price FROM mods");
            
            System.out.println("\n📋 MODS DANS LA BASE:");
            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println("   " + count + ". " + rs.getString("title") + " - " + rs.getDouble("price") + " €");
            }
            
            System.out.println("\n✅ Total: " + count + " mods trouvés");
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}