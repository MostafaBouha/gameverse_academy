package ma.ac.esi.gameverseacademy.controller;
 
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ac.esi.gameverseacademy.model.Mod;
import ma.ac.esi.gameverseacademy.service.ModService;
import java.io.IOException;
 
@WebServlet("/ModSubmitController")
public class ModSubmitController extends HttpServlet {
 
    private ModService modService = new ModService();
    
    // Affiche le formulaire de soumission
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Vérifier que l'utilisateur est connecté
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/submitMod.jsp")
               .forward(request, response);
    }
    
    // Traite la soumission du formulaire
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
 
        // 1. Vérifier que l'utilisateur est connecté
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }
 
        // 2. Récupérer les paramètres du formulaire
        String title       = request.getParameter("title");
        String category    = request.getParameter("category");
        String author      = request.getParameter("author");
        String description = request.getParameter("description");
        String priceStr    = request.getParameter("price"); // 🔥 NOUVEAU - Récupération du prix
        
        // 3. Validation des champs obligatoires
        if (title == null || title.trim().isEmpty()) {
            request.setAttribute("error", "Le titre est obligatoire.");
            request.getRequestDispatcher("/WEB-INF/views/submitMod.jsp")
                   .forward(request, response);
            return;
        }
        
        if (category == null || category.trim().isEmpty()) {
            request.setAttribute("error", "La catégorie est obligatoire.");
            request.getRequestDispatcher("/WEB-INF/views/submitMod.jsp")
                   .forward(request, response);
            return;
        }
        
        // 4. Construire l'objet Mod
        Mod mod = new Mod();
        mod.setTitle(title.trim());
        mod.setCategory(category.trim());
        mod.setAuthor(author != null ? author.trim() : (String) session.getAttribute("user"));
        mod.setDescription(description != null ? description.trim() : "");
        
        // 5. Gestion du prix 🔥 NOUVEAU
        double price = 29.99; // Prix par défaut
        if (priceStr != null && !priceStr.trim().isEmpty()) {
            try {
                price = Double.parseDouble(priceStr);
                if (price < 0) {
                    price = 0;
                }
                if (price > 999.99) {
                    price = 999.99; // Prix maximum
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Le prix doit être un nombre valide.");
                request.getRequestDispatcher("/WEB-INF/views/submitMod.jsp")
                       .forward(request, response);
                return;
            }
        }
        mod.setPrice(price);
        
        // 6. Options supplémentaires (champs optionnels)
        String developer = request.getParameter("developer");
        String publisher = request.getParameter("publisher");
        String platform = request.getParameter("platform");
        String releaseDate = request.getParameter("releaseDate");
        String metacriticStr = request.getParameter("metacritic");
        
        if (developer != null && !developer.trim().isEmpty()) {
            mod.setDeveloper(developer.trim());
        }
        if (publisher != null && !publisher.trim().isEmpty()) {
            mod.setPublisher(publisher.trim());
        }
        if (platform != null && !platform.trim().isEmpty()) {
            mod.setPlatform(platform.trim());
        }
        if (releaseDate != null && !releaseDate.trim().isEmpty()) {
            mod.setReleaseDate(releaseDate.trim());
        }
        if (metacriticStr != null && !metacriticStr.trim().isEmpty()) {
            try {
                mod.setMetacritic(Integer.parseInt(metacriticStr));
            } catch (NumberFormatException e) {
                // Ignorer, garder la valeur par défaut (0)
            }
        }
 
        // 7. Appeler le service pour insérer le mod
        boolean success = modService.submitMod(mod);
 
        // 8. Transmettre le résultat à la JSP
        if (success) {
            session.setAttribute("message", "✅ Votre mod \"" + title + "\" a été ajouté avec succès ! Prix: " + price + " €");
            session.setAttribute("messageType", "success");
            response.sendRedirect(request.getContextPath() + "/mods");
        } else {
            request.setAttribute("error", "❌ Erreur lors de la soumission. Vérifiez les champs et réessayez.");
            request.setAttribute("title", title);
            request.setAttribute("category", category);
            request.setAttribute("author", author);
            request.setAttribute("description", description);
            request.setAttribute("price", priceStr);
            request.getRequestDispatcher("/WEB-INF/views/submitMod.jsp")
                   .forward(request, response);
        }
    }
}