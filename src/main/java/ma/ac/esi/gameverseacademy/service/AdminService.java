package ma.ac.esi.gameverseacademy.service;

import ma.ac.esi.gameverseacademy.model.User;
import ma.ac.esi.gameverseacademy.repository.UserRepository;
import ma.ac.esi.gameverseacademy.repository.ModRepository;

import java.sql.SQLException;
import java.util.List;

public class AdminService {
    
    private UserRepository userRepository = new UserRepository();
    private ModRepository modRepository = new ModRepository();
    
    // Récupérer tous les utilisateurs
    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll();
    }
    
    // AJOUT 1: Récupérer le nombre total de mods
    public int getTotalMods() throws SQLException {
        return modRepository.countAll();
    }
    
    // AJOUT 2: Récupérer le nombre de mods en attente
    public int getPendingMods() throws SQLException {
        return modRepository.countPending();
    }
    
    // Supprimer un mod
    public boolean deleteMod(int modId) throws SQLException {
        return modRepository.delete(modId);
    }
    
    // Mettre à jour le rôle d'un utilisateur
    public boolean updateUserRole(String userEmail, String newRole) throws SQLException {
        return userRepository.updateRole(userEmail, newRole);
    }
}