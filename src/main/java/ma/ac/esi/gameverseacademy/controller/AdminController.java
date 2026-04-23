package ma.ac.esi.gameverseacademy.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.ac.esi.gameverseacademy.model.User;
import ma.ac.esi.gameverseacademy.service.AdminService;
import ma.ac.esi.gameverseacademy.service.UserService;
import ma.ac.esi.gameverseacademy.util.AuthUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin")
public class AdminController extends HttpServlet {
    
    private AdminService adminService = new AdminService();
    private UserService userService = new UserService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Vérifier si l'utilisateur est ADMIN
        if (AuthUtil.redirectIfNotAdmin(request, response)) {
            return;
        }
        
        try {
            // Récupérer l'admin connecté
            User admin = AuthUtil.getCurrentUser(request);
            
            // Récupérer tous les utilisateurs
            List<User> allUsers = userService.getAllUsers();
            
            // Statistiques (à adapter selon votre base)
            int totalUsers = allUsers.size();
            
            request.setAttribute("admin", admin);
            request.setAttribute("allUsers", allUsers);
            request.setAttribute("totalUsers", totalUsers);
            
            request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp")
                   .forward(request, response);
                   
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/error.html");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (AuthUtil.redirectIfNotAdmin(request, response)) {
            return;
        }
        
        String action = request.getParameter("action");
        
        try {
            if ("updateRole".equals(action)) {
                String userEmail = request.getParameter("userEmail");
                String newRole = request.getParameter("newRole");
                
                boolean updated = userService.updateUserRole(userEmail, newRole);
                
                if (updated) {
                    System.out.println("Rôle mis à jour pour " + userEmail + " -> " + newRole);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect(request.getContextPath() + "/admin");
    }
}