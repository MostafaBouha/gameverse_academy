package ma.ac.esi.gameverseacademy.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ac.esi.gameverseacademy.model.User;
import java.io.IOException;

public class AuthUtil {
    
    public static boolean isAuthenticated(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("user") != null;
    }
    
    public static User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            Object user = session.getAttribute("user");
            if (user instanceof User) {
                return (User) user;
            }
        }
        return null;
    }
    
    public static boolean hasRole(HttpServletRequest request, String role) {
        User user = getCurrentUser(request);
        return user != null && role.equalsIgnoreCase(user.getRole());
    }
    
    public static boolean isAdmin(HttpServletRequest request) {
        return hasRole(request, "ADMIN");
    }
    
    public static boolean redirectIfNotAuthenticated(HttpServletRequest request, 
                                                      HttpServletResponse response) 
            throws IOException {
        if (!isAuthenticated(request)) {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return true;
        }
        return false;
    }
    
    public static boolean redirectIfNotAdmin(HttpServletRequest request, 
                                              HttpServletResponse response) 
            throws IOException {
        if (!isAuthenticated(request)) {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return true;
        }
        
        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/error403.html");
            return true;
        }
        
        return false;
    }
    
    public static String getUserEmail(HttpServletRequest request) {
        User user = getCurrentUser(request);
        return user != null ? user.getEmail() : null;
    }
    
    public static void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }
}