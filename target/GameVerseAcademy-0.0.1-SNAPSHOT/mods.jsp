<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ac.esi.gameverseacademy.model.Mod" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>GameVerse Academy — Gestion des Mods</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body { 
            font-family: 'Segoe UI', Arial, sans-serif; 
            background: linear-gradient(135deg, #1A1A2E 0%, #16213E 100%); 
            color: #fff; 
            min-height: 100vh;
            margin: 0; 
            padding: 20px;
        }
        
        .container { 
            max-width: 1300px; 
            margin: 0 auto; 
            padding: 20px; 
        }
        
        /* Header avec titre et actions */
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            flex-wrap: wrap;
            gap: 20px;
            background: rgba(255, 255, 255, 0.05);
            padding: 20px;
            border-radius: 12px;
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.1);
        }
        
        .header-left {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        
        h1 { 
            color: #4A90D9; 
            margin: 0;
            font-size: 28px;
            font-weight: 600;
            text-shadow: 0 2px 4px rgba(0,0,0,0.3);
        }
        
        .header-actions {
            display: flex;
            align-items: center;
            gap: 15px;
            flex-wrap: wrap;
        }
        
        /* Informations utilisateur */
        .user-info {
            background: rgba(74, 144, 217, 0.15);
            padding: 10px 20px;
            border-radius: 30px;
            color: #fff;
            border: 1px solid rgba(74, 144, 217, 0.3);
            display: inline-flex;
            align-items: center;
            gap: 10px;
            font-weight: 500;
            backdrop-filter: blur(5px);
        }
        
        .user-info i {
            color: #4A90D9;
            font-size: 1.2em;
        }
        
        /* Boutons */
        .btn {
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            display: inline-flex;
            align-items: center;
            gap: 8px;
            border: none;
            cursor: pointer;
            font-size: 14px;
            transition: all 0.3s ease;
            border: 1px solid transparent;
        }
        
        .btn-add {
            background: #4A90D9;
            color: white;
            box-shadow: 0 4px 15px rgba(74, 144, 217, 0.3);
        }
        
        .btn-add:hover {
            background: #357ABD;
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(74, 144, 217, 0.4);
        }
        
        .btn-edit {
            background: #28a745;
            color: white;
            padding: 6px 12px;
            font-size: 12px;
        }
        
        .btn-edit:hover {
            background: #218838;
            transform: translateY(-2px);
            box-shadow: 0 4px 10px rgba(40, 167, 69, 0.3);
        }
        
        .btn-delete {
            background: #dc3545;
            color: white;
            padding: 6px 12px;
            font-size: 12px;
        }
        
        .btn-delete:hover {
            background: #c82333;
            transform: translateY(-2px);
            box-shadow: 0 4px 10px rgba(220, 53, 69, 0.3);
        }
        
        .btn-logout {
            background: rgba(220, 53, 69, 0.8);
            color: white;
            padding: 8px 16px;
            border-radius: 20px;
            backdrop-filter: blur(5px);
        }
        
        .btn-logout:hover {
            background: #dc3545;
            transform: translateY(-2px);
        }
        
        .btn-category {
            background: rgba(255, 255, 255, 0.1);
            color: white;
            padding: 8px 16px;
            border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.2);
        }
        
        .btn-category:hover {
            background: rgba(255, 255, 255, 0.2);
            transform: translateY(-2px);
        }
        
        .btn-category.active {
            background: #4A90D9;
            border-color: #4A90D9;
        }
        
        /* Messages d'alerte */
        .message {
            padding: 15px 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            display: flex;
            align-items: center;
            gap: 10px;
            animation: slideDown 0.3s ease;
        }
        
        @keyframes slideDown {
            from {
                opacity: 0;
                transform: translateY(-20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        .message.success {
            background: rgba(40, 167, 69, 0.2);
            border: 1px solid #28a745;
            color: #d4edda;
        }
        
        .message.error {
            background: rgba(220, 53, 69, 0.2);
            border: 1px solid #dc3545;
            color: #f8d7da;
        }
        
        .message.info {
            background: rgba(74, 144, 217, 0.2);
            border: 1px solid #4A90D9;
            color: #cce5ff;
        }
        
        /* Barre de filtres */
        .filters {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            flex-wrap: wrap;
            background: rgba(255, 255, 255, 0.05);
            padding: 15px;
            border-radius: 10px;
        }
        
        .filter-group {
            display: flex;
            align-items: center;
            gap: 10px;
        }
        
        .filter-input {
            padding: 8px 15px;
            border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            background: rgba(255, 255, 255, 0.1);
            color: white;
            font-size: 14px;
        }
        
        .filter-input::placeholder {
            color: rgba(255, 255, 255, 0.5);
        }
        
        .filter-input:focus {
            outline: none;
            border-color: #4A90D9;
            background: rgba(255, 255, 255, 0.15);
        }
        
        /* Tableau */
        .table-container {
            background: rgba(255, 255, 255, 0.05);
            border-radius: 12px;
            overflow: hidden;
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.1);
        }
        
        table { 
            width: 100%; 
            border-collapse: collapse; 
            color: #fff; 
        }
        
        th { 
            background: rgba(30, 58, 95, 0.8);
            color: white; 
            padding: 15px; 
            text-align: left; 
            font-weight: 600;
            font-size: 14px;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            border-bottom: 2px solid #4A90D9;
        }
        
        td { 
            padding: 15px; 
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            font-size: 14px;
        }
        
        tr:last-child td {
            border-bottom: none;
        }
        
        tr:hover { 
            background: rgba(255, 255, 255, 0.1); 
            transition: background 0.3s ease;
        }
        
        .action-cell {
            display: flex;
            gap: 8px;
            justify-content: flex-start;
        }
        
        .badge {
            padding: 4px 8px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: 600;
            background: rgba(74, 144, 217, 0.2);
            border: 1px solid rgba(74, 144, 217, 0.3);
            display: inline-block;
        }
        
        /* Message vide */
        .empty-message {
            text-align: center;
            padding: 60px 40px;
            background: rgba(255, 255, 255, 0.05);
            color: rgba(255, 255, 255, 0.7);
            border-radius: 12px;
            border: 1px solid rgba(255, 255, 255, 0.1);
            margin-top: 20px;
        }
        
        .empty-message i {
            font-size: 64px;
            color: #4A90D9;
            margin-bottom: 20px;
            opacity: 0.5;
        }
        
        .empty-message p {
            font-size: 18px;
            margin-bottom: 25px;
        }
        
        /* Statistiques */
        .stats {
            display: flex;
            gap: 20px;
            margin-bottom: 20px;
            flex-wrap: wrap;
        }
        
        .stat-card {
            background: rgba(255, 255, 255, 0.05);
            border: 1px solid rgba(255, 255, 255, 0.1);
            border-radius: 10px;
            padding: 15px 25px;
            display: flex;
            align-items: center;
            gap: 15px;
            backdrop-filter: blur(5px);
        }
        
        .stat-icon {
            font-size: 24px;
            color: #4A90D9;
        }
        
        .stat-info h3 {
            font-size: 14px;
            color: rgba(255, 255, 255, 0.7);
            margin-bottom: 5px;
        }
        
        .stat-info span {
            font-size: 24px;
            font-weight: bold;
            color: #4A90D9;
        }
        
        /* Responsive */
        @media (max-width: 768px) {
            .header {
                flex-direction: column;
                align-items: flex-start;
            }
            
            .header-actions {
                width: 100%;
                justify-content: flex-start;
            }
            
            table {
                font-size: 13px;
            }
            
            th, td {
                padding: 10px;
            }
            
            .action-cell {
                flex-direction: column;
            }
            
            .btn-edit, .btn-delete {
                width: 100%;
                justify-content: center;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        
        <% 
            // Récupération des messages de notification
            String message = (String) request.getAttribute("message");
            String messageType = (String) request.getAttribute("messageType");
            
            // Récupération de la liste des mods
            List<Mod> mods = (List<Mod>) request.getAttribute("mods");
            String currentCategory = (String) request.getAttribute("category");
            
            // Statistiques (à calculer si nécessaire)
            int totalMods = mods != null ? mods.size() : 0;
            long totalDownloads = 0;
            if (mods != null) {
                totalDownloads = mods.stream().mapToInt(Mod::getDownloads).sum();
            }
        %>
        
        <!-- Affichage des messages -->
        <% if (message != null && !message.isEmpty()) { %>
            <div class="message <%= messageType != null ? messageType : "info" %>">
                <i class="bi <%= "success".equals(messageType) ? "bi-check-circle-fill" : 
                                   ("error".equals(messageType) ? "bi-exclamation-triangle-fill" : "bi-info-circle-fill") %>"></i>
                <%= message %>
            </div>
        <% } %>
        
        <!-- Header principal -->
        <div class="header">
            <div class="header-left">
                <i class="bi bi-grid-3x3-gap-fill" style="font-size: 32px; color: #4A90D9;"></i>
                <h1>Gestion des Mods</h1>
            </div>
            
            <div class="header-actions">
                <!-- Informations utilisateur -->
                <div class="user-info">
                    <i class="bi bi-person-circle"></i>
                    <span>
                        <%= session.getAttribute("user") != null
                              ? session.getAttribute("user") : "Visiteur" %>
                    </span>
                </div>
                
                <!-- Bouton d'ajout -->
                <a href="<%= request.getContextPath() %>/mod-form.jsp" class="btn btn-add">
                    <i class="bi bi-plus-circle"></i> Nouveau mod
                </a>
                
                <!-- Formulaire de déconnexion -->
                <form action="<%= request.getContextPath() %>/LogoutController" method="post" style="display: inline;">
                    <button type="submit" class="btn btn-logout">
                        <i class="bi bi-box-arrow-right"></i> Déconnexion
                    </button>
                </form>
            </div>
        </div>
        
        <!-- Statistiques -->
        <div class="stats">
            <div class="stat-card">
                <div class="stat-icon">
                    <i class="bi bi-grid"></i>
                </div>
                <div class="stat-info">
                    <h3>Total des mods</h3>
                    <span><%= totalMods %></span>
                </div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon">
                    <i class="bi bi-download"></i>
                </div>
                <div class="stat-info">
                    <h3>Téléchargements totaux</h3>
                    <span><%= totalDownloads %></span>
                </div>
            </div>
            
            <div class="stat-card">
                <div class="stat-icon">
                    <i class="bi bi-tags"></i>
                </div>
                <div class="stat-info">
                    <h3>Catégories</h3>
                    <span><%= mods != null ? mods.stream().map(Mod::getCategory).distinct().count() : 0 %></span>
                </div>
            </div>
        </div>
        
        <!-- Filtres -->
        <div class="filters">
            <div class="filter-group">
                <i class="bi bi-search"></i>
                <input type="text" class="filter-input" placeholder="Rechercher..." id="searchInput">
            </div>
            
            <div class="filter-group">
                <i class="bi bi-tag"></i>
                <select class="filter-input" id="categoryFilter" onchange="filterByCategory(this.value)">
                    <option value="">Toutes les catégories</option>
                    <% 
                        if (mods != null) {
                            mods.stream()
                                .map(Mod::getCategory)
                                .distinct()
                                .sorted()
                                .forEach(category -> {
                                    out.println("<option value=\"" + category + "\"");
                                    if (category.equals(currentCategory)) {
                                        out.println(" selected");
                                    }
                                    out.println(">" + category + "</option>");
                                });
                        }
                    %>
                </select>
            </div>
            
            <a href="<%= request.getContextPath() %>/mods" class="btn btn-category">
                <i class="bi bi-arrow-repeat"></i> Réinitialiser
            </a>
        </div>
        
        <!-- Tableau des mods -->
        <div class="table-container">
            <% if (mods != null && !mods.isEmpty()) { %>
                <table id="modsTable">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Titre</th>
                            <th>Catégorie</th>
                            <th>Auteur</th>
                            <th>Description</th>
                            <th>Téléchargements</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Mod mod : mods) { %>
                            <tr class="mod-row" data-category="<%= mod.getCategory() %>">
                                <td><span class="badge">#<%= mod.getId() %></span></td>
                                <td><strong><%= mod.getTitle() %></strong></td>
                                <td><span class="badge"><%= mod.getCategory() %></span></td>
                                <td><i class="bi bi-person"></i> <%= mod.getAuthor() %></td>
                                <td><%= mod.getDescription() != null ? mod.getDescription() : "Aucune description" %></td>
                                <td><i class="bi bi-download"></i> <%= mod.getDownloads() %></td>
                                <td class="action-cell">
                                    <a href="<%= request.getContextPath() %>/mods?action=edit&id=<%= mod.getId() %>" 
                                       class="btn btn-edit">
                                        <i class="bi bi-pencil"></i> Modifier
                                    </a>
                                    <a href="<%= request.getContextPath() %>/mods?action=delete&id=<%= mod.getId() %>" 
                                       class="btn btn-delete" 
                                       onclick="return confirm('Êtes-vous sûr de vouloir supprimer le mod \"<%= mod.getTitle() %>\" ? Cette action est irréversible.')">
                                        <i class="bi bi-trash"></i> Supprimer
                                    </a>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <div class="empty-message">
                    <i class="bi bi-emoji-frown"></i>
                    <p>Aucun mod trouvé.</p>
                    <p>Soyez le premier à ajouter un mod !</p>
                    <a href="<%= request.getContextPath() %>/mod-form.jsp" class="btn btn-add" style="margin-top: 20px;">
                        <i class="bi bi-plus-circle"></i> Ajouter le premier mod
                    </a>
                </div>
            <% } %>
        </div>
    </div>
    
    <!-- JavaScript pour les filtres -->
    <script>
        // Filtre par recherche textuelle
        document.getElementById('searchInput').addEventListener('keyup', function() {
            const searchValue = this.value.toLowerCase();
            const rows = document.querySelectorAll('.mod-row');
            
            rows.forEach(row => {
                const title = row.cells[1].textContent.toLowerCase();
                const author = row.cells[3].textContent.toLowerCase();
                const description = row.cells[4].textContent.toLowerCase();
                
                if (title.includes(searchValue) || 
                    author.includes(searchValue) || 
                    description.includes(searchValue)) {
                    row.style.display = '';
                } else {
                    row.style.display = 'none';
                }
            });
        });
        
        // Filtre par catégorie
        function filterByCategory(category) {
            if (category) {
                window.location.href = '<%= request.getContextPath() %>/mods?category=' + encodeURIComponent(category);
            } else {
                window.location.href = '<%= request.getContextPath() %>/mods';
            }
        }
        
        // Auto-hide des messages après 5 secondes
        setTimeout(function() {
            const messages = document.querySelectorAll('.message');
            messages.forEach(message => {
                message.style.transition = 'opacity 0.5s ease';
                message.style.opacity = '0';
                setTimeout(() => message.remove(), 500);
            });
        }, 5000);
        
        // Confirmation avant suppression
        function confirmDelete(title) {
            return confirm('Êtes-vous sûr de vouloir supprimer le mod "' + title + '" ? Cette action est irréversible.');
        }
    </script>
</body>
</html>