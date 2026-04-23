package ma.ac.esi.gameverseacademy.repository;

import ma.ac.esi.gameverseacademy.model.Mod;
import ma.ac.esi.gameverseacademy.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModRepository {
    
    // Récupérer tous les mods
    public List<Mod> getAllMods() {
        List<Mod> mods = new ArrayList<>();
        String sql = "SELECT * FROM mods ORDER BY id DESC";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            resultset = statement.executeQuery();
            
            while (resultset.next()) {
                Mod mod = new Mod();
                mod.setId(resultset.getInt("id"));
                mod.setTitle(resultset.getString("title"));
                mod.setCategory(resultset.getString("category"));
                mod.setAuthor(resultset.getString("author"));
                mod.setDescription(resultset.getString("description"));
                mod.setDownloads(resultset.getInt("downloads"));
                mod.setCreatedAt(resultset.getTimestamp("created_at"));
                mod.setDeveloper(resultset.getString("developer"));
                mod.setPublisher(resultset.getString("publisher"));
                mod.setPlatform(resultset.getString("platform"));
                mod.setReleaseDate(resultset.getString("release_date"));
                mod.setMetacritic(resultset.getInt("metacritic"));
                mod.setPrice(resultset.getDouble("price")); // 🔥 PRIX AJOUTÉ
                
                mods.add(mod);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return mods;
    }
    
    // Récupérer un mod par son ID
    public Mod getModById(int id) {
        String sql = "SELECT * FROM mods WHERE id = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            resultset = statement.executeQuery();
            
            if (resultset.next()) {
                Mod mod = new Mod();
                mod.setId(resultset.getInt("id"));
                mod.setTitle(resultset.getString("title"));
                mod.setCategory(resultset.getString("category"));
                mod.setAuthor(resultset.getString("author"));
                mod.setDescription(resultset.getString("description"));
                mod.setDownloads(resultset.getInt("downloads"));
                mod.setCreatedAt(resultset.getTimestamp("created_at"));
                mod.setDeveloper(resultset.getString("developer"));
                mod.setPublisher(resultset.getString("publisher"));
                mod.setPlatform(resultset.getString("platform"));
                mod.setReleaseDate(resultset.getString("release_date"));
                mod.setMetacritic(resultset.getInt("metacritic"));
                mod.setPrice(resultset.getDouble("price")); // 🔥 PRIX AJOUTÉ
                return mod;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return null;
    }
    
    // Récupérer les mods par catégorie
    public List<Mod> getModsByCategory(String category) {
        List<Mod> mods = new ArrayList<>();
        String sql = "SELECT * FROM mods WHERE category = ? ORDER BY id DESC";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, category);
            resultset = statement.executeQuery();
            
            while (resultset.next()) {
                Mod mod = new Mod();
                mod.setId(resultset.getInt("id"));
                mod.setTitle(resultset.getString("title"));
                mod.setCategory(resultset.getString("category"));
                mod.setAuthor(resultset.getString("author"));
                mod.setDescription(resultset.getString("description"));
                mod.setDownloads(resultset.getInt("downloads"));
                mod.setCreatedAt(resultset.getTimestamp("created_at"));
                mod.setDeveloper(resultset.getString("developer"));
                mod.setPublisher(resultset.getString("publisher"));
                mod.setPlatform(resultset.getString("platform"));
                mod.setReleaseDate(resultset.getString("release_date"));
                mod.setMetacritic(resultset.getInt("metacritic"));
                mod.setPrice(resultset.getDouble("price")); // 🔥 PRIX AJOUTÉ
                mods.add(mod);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return mods;
    }
    
    // Insérer un nouveau mod (avec prix)
    public boolean insertMod(Mod mod) {
        String sql = "INSERT INTO mods (title, category, author, description, price, downloads, developer, publisher, platform, release_date, metacritic) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, mod.getTitle());
            statement.setString(2, mod.getCategory());
            statement.setString(3, mod.getAuthor());
            statement.setString(4, mod.getDescription());
            statement.setDouble(5, mod.getPrice()); // 🔥 PRIX AJOUTÉ
            statement.setInt(6, mod.getDownloads());
            statement.setString(7, mod.getDeveloper());
            statement.setString(8, mod.getPublisher());
            statement.setString(9, mod.getPlatform());
            statement.setString(10, mod.getReleaseDate());
            statement.setInt(11, mod.getMetacritic());
            
            int rowsInserted = statement.executeUpdate();
            
            // Récupérer l'ID généré
            if (rowsInserted > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        mod.setId(generatedKeys.getInt(1));
                    }
                }
            }
            
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }
    
    // Insérer un nouveau mod (version simplifiée sans tous les champs)
    public boolean insertSimpleMod(Mod mod) {
        String sql = "INSERT INTO mods (title, category, author, description, price) VALUES (?, ?, ?, ?, ?)";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, mod.getTitle());
            statement.setString(2, mod.getCategory());
            statement.setString(3, mod.getAuthor());
            statement.setString(4, mod.getDescription());
            statement.setDouble(5, mod.getPrice()); // 🔥 PRIX AJOUTÉ
            
            int rowsInserted = statement.executeUpdate();
            
            if (rowsInserted > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        mod.setId(generatedKeys.getInt(1));
                    }
                }
            }
            
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }

    /**
     * Met à jour un mod dans la base de données
     * @param mod Le mod avec les nouvelles valeurs
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateMod(Mod mod) {
        String sql = "UPDATE mods SET title = ?, category = ?, author = ?, description = ?, price = ?, developer = ?, publisher = ?, platform = ?, release_date = ?, metacritic = ? WHERE id = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, mod.getTitle());
            statement.setString(2, mod.getCategory());
            statement.setString(3, mod.getAuthor());
            statement.setString(4, mod.getDescription());
            statement.setDouble(5, mod.getPrice()); // 🔥 PRIX AJOUTÉ
            statement.setString(6, mod.getDeveloper());
            statement.setString(7, mod.getPublisher());
            statement.setString(8, mod.getPlatform());
            statement.setString(9, mod.getReleaseDate());
            statement.setInt(10, mod.getMetacritic());
            statement.setInt(11, mod.getId());
            
            int rowsUpdated = statement.executeUpdate();
            System.out.println("Update mod - rows affected: " + rowsUpdated);
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du mod ID " + mod.getId() + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }
    
    // Version simplifiée de la mise à jour
    public boolean updateSimpleMod(Mod mod) {
        String sql = "UPDATE mods SET title = ?, category = ?, author = ?, description = ?, price = ? WHERE id = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, mod.getTitle());
            statement.setString(2, mod.getCategory());
            statement.setString(3, mod.getAuthor());
            statement.setString(4, mod.getDescription());
            statement.setDouble(5, mod.getPrice()); // 🔥 PRIX AJOUTÉ
            statement.setInt(6, mod.getId());
            
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }

    /**
     * Supprime un mod de la base de données
     * @param id L'identifiant du mod à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteMod(int id) {
        String sql = "DELETE FROM mods WHERE id = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            
            int rowsDeleted = statement.executeUpdate();
            System.out.println("Delete mod - rows affected: " + rowsDeleted);
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du mod ID " + id + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }
    
    // Méthodes pour AdminService (statistiques)
    
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM mods";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            resultset = statement.executeQuery();
            
            if (resultset.next()) {
                return resultset.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return 0;
    }
    
    public int countPending() throws SQLException {
        String sql = "SELECT COUNT(*) FROM mods WHERE status = 'PENDING'";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            resultset = statement.executeQuery();
            
            if (resultset.next()) {
                return resultset.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return 0;
    }
    
    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT SUM(price) FROM mods";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            resultset = statement.executeQuery();
            
            if (resultset.next()) {
                return resultset.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return 0;
    }
    
    public boolean delete(int modId) throws SQLException {
        return deleteMod(modId);
    }
}