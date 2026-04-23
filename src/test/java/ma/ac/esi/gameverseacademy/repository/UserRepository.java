package ma.ac.esi.gameverseacademy.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.ac.esi.gameverseacademy.model.User;
import ma.ac.esi.gameverseacademy.util.DBUtil;

public class UserRepository {
	
	public boolean userExists( String email, String password) throws SQLException
	{
		
		String sql="SELECT * from users where email=? and password =?";
		
		Connection connection= DBUtil.getConnection();
		PreparedStatement statement;
		
		try {
			statement = connection.prepareStatement(sql);
			
			statement.setString(1, email);
			statement.setString(2, password);
			ResultSet resultset= statement.executeQuery();
			if (resultset.next())
				return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
		
	}
    
    // AJOUT 1: findAll() - Récupérer tous les utilisateurs
    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            resultset = statement.executeQuery();
            
            while (resultset.next()) {
                String email = resultset.getString("email");
                String password = resultset.getString("password");
                String role = resultset.getString("role");
                if (role == null) role = "USER";
                
                User user = new User(email, password, role);
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return users;
    }
    
    // AJOUT 2: updateRole() - Mettre à jour le rôle
    public boolean updateRole(String email, String newRole) throws SQLException {
        String sql = "UPDATE users SET role = ? WHERE email = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, newRole);
            statement.setString(2, email);
            
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
    }
    
    // AJOUT 3: findByEmail() - Récupérer un utilisateur par email
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        
        try {
            connection = DBUtil.getConnection();
            statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            resultset = statement.executeQuery();
            
            if (resultset.next()) {
                String password = resultset.getString("password");
                String role = resultset.getString("role");
                if (role == null) role = "USER";
                return new User(email, password, role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (resultset != null) try { resultset.close(); } catch (SQLException e) {}
            if (statement != null) try { statement.close(); } catch (SQLException e) {}
            if (connection != null) try { connection.close(); } catch (SQLException e) {}
        }
        return null;
    }
}