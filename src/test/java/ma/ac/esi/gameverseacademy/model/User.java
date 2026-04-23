package ma.ac.esi.gameverseacademy.model;

public class User {
    
    private String email;
    private String password;
    private String role; // Ajout du champ rôle
    
    public User(String email, String password) {
        super();
        this.email = email;
        this.password = password;
        this.role = "USER"; // Rôle par défaut
    }
    
    // Constructeur avec rôle
    public User(String email, String password, String role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    // Méthodes utilitaires pour vérifier les rôles
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
    
    public boolean isUser() {
        return "USER".equalsIgnoreCase(role);
    }
    
    @Override
    public String toString() {
        return "User [email=" + email + ", role=" + role + "]";
    }
}