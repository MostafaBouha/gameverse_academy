package ma.ac.esi.gameverseacademy.service;

import java.sql.SQLException;
import java.util.List;

import ma.ac.esi.gameverseacademy.model.User;
import ma.ac.esi.gameverseacademy.repository.UserRepository;


    
    public class UserService {
    	
    	
    	private final UserRepository userRepository;
    	
    	
    	public UserService() {
    		super();
    		this.userRepository = new UserRepository();
    	}


    	

    	public boolean finUserByCredentials(String login, String password) throws SQLException
    	{
    		return userRepository.userExists(login, password);
    		
    	}
    
    // AJOUT 1: Récupérer tous les utilisateurs
    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }
    
    // AJOUT 2: Mettre à jour le rôle d'un utilisateur (celle qui manque)
    public boolean updateUserRole(String email, String newRole) throws SQLException {
        return userRepository.updateRole(email, newRole);
    }
    
    // AJOUT 3: Récupérer un utilisateur par email (optionnel mais utile)
    public User getUserByEmail(String email) throws SQLException {
        return userRepository.findByEmail(email);
    }
}