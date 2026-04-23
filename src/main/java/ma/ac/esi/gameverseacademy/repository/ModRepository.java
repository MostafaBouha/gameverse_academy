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
        String sql = "SELECT * FROM mods";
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
                // Ajouter d'autres champs si nécessaire
                // mod.setDateCreation(resultset.getTimestamp("date_creation"));
                // mod.setStatus(resultset.getString("status"));
                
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
    
    // Insérer un nouveau mod
    public boolean insertMod(Mod mod) {
        String sql = "INSERT INTO mods (title, category, author, description) VALUES (?, ?, ?, ?)";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, mod.getTitle());
            statement.setString(2, mod.getCategory());
            statement.setString(3, mod.getAuthor());
            statement.setString(4, mod.getDescription());
            
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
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
    
    public boolean delete(int modId) throws SQLException {
        String sql = "DELETE FROM mods WHERE id = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setInt(1, modId);
            
            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }
}