package ma.ac.esi.gameverseacademy.controller;

import ma.ac.esi.gameverseacademy.model.Mod;
import ma.ac.esi.gameverseacademy.service.ModService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/mods")
public class ModController extends HttpServlet {
    
    private ModService modService = new ModService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("=== ModController.doGet() appelé ===");
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            System.out.println("Utilisateur non connecté, redirection vers login");
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }
        
        System.out.println("Utilisateur connecté: " + session.getAttribute("user"));

        // Traitement des actions (edit, delete)
        String action = request.getParameter("action");
        String idParam = request.getParameter("id");
        
        if ("edit".equals(action) && idParam != null) {
            // Afficher formulaire d'édition
            try {
                int id = Integer.parseInt(idParam);
                Mod mod = modService.getModById(id);
                if (mod != null) {
                    request.setAttribute("mod", mod);
                    request.getRequestDispatcher("/mod-form.jsp").forward(request, response);
                    return;
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        } else if ("delete".equals(action) && idParam != null) {
            // Supprimer un mod
            try {
                int id = Integer.parseInt(idParam);
                boolean deleted = modService.deleteMod(id);
                if (deleted) {
                    session.setAttribute("message", "Mod supprimé avec succès");
                    session.setAttribute("messageType", "success");
                } else {
                    session.setAttribute("message", "Erreur lors de la suppression");
                    session.setAttribute("messageType", "error");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            response.sendRedirect(request.getContextPath() + "/mods");
            return;
        }

        // Affichage normal de la liste
        String category = request.getParameter("category");
        List<Mod> mods;
        
        if (category != null && !category.trim().isEmpty()) {
            System.out.println("Filtrage par catégorie: " + category);
            mods = modService.getModsByCategory(category);
        } else {
            System.out.println("Récupération de tous les mods");
            mods = modService.getAllMods();
        }
        
        // Debug - Afficher le nombre de mods
        System.out.println("Nombre de mods récupérés: " + (mods != null ? mods.size() : "null"));
        
        if (mods != null && !mods.isEmpty()) {
            for (Mod mod : mods) {
                System.out.println("  - " + mod.getTitle() + " | " + mod.getPrice() + " €");
            }
        } else {
            System.out.println("Aucun mod trouvé dans la base !");
        }

        request.setAttribute("mods", mods);
        request.setAttribute("category", category);
        
        // Gestion des messages de session
        String message = (String) session.getAttribute("message");
        String messageType = (String) session.getAttribute("messageType");
        if (message != null) {
            request.setAttribute("message", message);
            request.setAttribute("messageType", messageType);
            session.removeAttribute("message");
            session.removeAttribute("messageType");
        }

        System.out.println("Forward vers /mods.jsp");
        request.getRequestDispatcher("/mods.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        
        System.out.println("=== ModController.doPost() appelé ===");
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            System.out.println("Utilisateur non connecté, redirection vers login");
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }
        
        String action = request.getParameter("action");
        System.out.println("Action: " + action);
        
        if ("add".equals(action)) {
            // Ajout d'un mod
            Mod mod = new Mod();
            mod.setTitle(request.getParameter("title"));
            mod.setCategory(request.getParameter("category"));
            mod.setAuthor(request.getParameter("author"));
            mod.setDescription(request.getParameter("description"));
            
            // Récupération du prix
            String priceStr = request.getParameter("price");
            double price = 29.99; // Prix par défaut
            if (priceStr != null && !priceStr.trim().isEmpty()) {
                try {
                    price = Double.parseDouble(priceStr);
                } catch (NumberFormatException e) {
                    System.out.println("Prix invalide, utilisation du prix par défaut");
                }
            }
            mod.setPrice(price);
            
            System.out.println("Ajout du mod: " + mod.getTitle() + " - " + mod.getPrice() + "€");
            
            boolean added = modService.submitMod(mod);
            
            if (added) {
                session.setAttribute("message", "Mod \"" + mod.getTitle() + "\" ajouté avec succès ! Prix: " + mod.getPrice() + " €");
                session.setAttribute("messageType", "success");
                System.out.println("Mod ajouté avec succès");
            } else {
                session.setAttribute("message", "Erreur lors de l'ajout du mod");
                session.setAttribute("messageType", "error");
                System.out.println("Erreur lors de l'ajout");
            }
            
        } else if ("update".equals(action)) {
            // Mise à jour d'un mod
            try {
                Mod mod = new Mod();
                mod.setId(Integer.parseInt(request.getParameter("id")));
                mod.setTitle(request.getParameter("title"));
                mod.setCategory(request.getParameter("category"));
                mod.setAuthor(request.getParameter("author"));
                mod.setDescription(request.getParameter("description"));
                
                // Récupération du prix
                String priceStr = request.getParameter("price");
                if (priceStr != null && !priceStr.trim().isEmpty()) {
                    mod.setPrice(Double.parseDouble(priceStr));
                }
                
                System.out.println("Mise à jour du mod ID " + mod.getId() + ": " + mod.getTitle());
                
                boolean updated = modService.updateMod(mod);
                
                if (updated) {
                    session.setAttribute("message", "Mod mis à jour avec succès");
                    session.setAttribute("messageType", "success");
                    System.out.println("Mod mis à jour avec succès");
                } else {
                    session.setAttribute("message", "Erreur lors de la mise à jour");
                    session.setAttribute("messageType", "error");
                    System.out.println("Erreur lors de la mise à jour");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                session.setAttribute("message", "ID ou prix invalide");
                session.setAttribute("messageType", "error");
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/mods");
    }
}