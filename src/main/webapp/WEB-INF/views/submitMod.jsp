<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Soumettre un mod — GameVerse Academy</title>
    <style>
        body { font-family: Arial, sans-serif; background: #0D1B2A; color: #CDD6F4; }
        .container { max-width: 600px; margin: 60px auto; background: #1E3A5F;
                     padding: 32px; border-radius: 10px; }
        h1   { color: #4A90D9; margin-bottom: 24px; }
        label { display: block; margin-top: 16px; font-weight: bold; }
        input, select, textarea {
            width: 100%; padding: 10px; margin-top: 6px;
            background: #0D1B2A; color: #CDD6F4;
            border: 1px solid #4A90D9; border-radius: 6px; box-sizing: border-box; }
        textarea { height: 120px; resize: vertical; }
        
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 24px;
        }
        
        .btn-submit {
            flex: 2;
            padding: 12px 28px;
            background: #4A90D9;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
            transition: background 0.3s ease;
        }
        
        .btn-submit:hover {
            background: #357ABD;
        }
        
        .btn-back {
            flex: 1;
            padding: 12px 28px;
            background: #6c757d;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
            text-decoration: none;
            display: inline-block;
            text-align: center;
            transition: background 0.3s ease;
        }
        
        .btn-back:hover {
            background: #5a6268;
        }
        
        .btn-view-mods {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background: #28a745;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            text-align: center;
            transition: background 0.3s ease;
        }
        
        .btn-view-mods:hover {
            background: #218838;
        }
        
        .success { 
            background: #1B5E20; 
            padding: 12px;
            border-radius: 6px; 
            margin-bottom: 16px; 
            text-align: center;
        }
        
        .error   { 
            background: #B71C1C; 
            padding: 12px;
            border-radius: 6px; 
            margin-bottom: 16px;
            text-align: center;
        }
        
        .action-section {
            margin-top: 20px;
            text-align: center;
            border-top: 1px solid #4A90D9;
            padding-top: 20px;
        }
    </style>
    
    <%-- Script pour redirection automatique vers mods.jsp après succès --%>
    <script>
        // Redirection automatique vers la liste des mods après 3 secondes
        setTimeout(function() {
            var successMessage = document.getElementById('successMessage');
            if (successMessage) {
                window.location.href = '<%= request.getContextPath() %>/mods';
            }
        }, 3000);
    </script>
</head>
<body>
<div class="container">
    <h1>Soumettre un nouveau mod</h1>
 
    <%-- Affichage du message de succès ou d'erreur --%>
    <% String message = (String) request.getAttribute("message"); %>
    <% String error   = (String) request.getAttribute("error");   %>
    
    <% if (message != null) { %>
        <div class="success" id="successMessage">
            <%= message %>
            <br>
            <small>Redirection vers la liste des mods dans 3 secondes...</small>
        </div>
    <% } %>
    
    <% if (error != null) { %>
        <div class="error"><%= error %></div>
    <% } %>
 
    <form action="<%= request.getContextPath() %>/ModSubmitController" method="post">
 
        <label for="title">Titre du mod *</label>
        <input type="text" id="title" name="title"
               placeholder="Ex: Ultra HD Texture Pack" required
               value="<%= request.getParameter("title") != null ? request.getParameter("title") : "" %>">
 
        <label for="category">Catégorie</label>
        <select id="category" name="category">
            <option value="Graphique" <%= "Graphique".equals(request.getParameter("category")) ? "selected" : "" %>>Graphique</option>
            <option value="Gameplay" <%= "Gameplay".equals(request.getParameter("category")) ? "selected" : "" %>>Gameplay</option>
            <option value="Son" <%= "Son".equals(request.getParameter("category")) ? "selected" : "" %>>Son</option>
            <option value="Map" <%= "Map".equals(request.getParameter("category")) ? "selected" : "" %>>Map</option>
            <option value="Script" <%= "Script".equals(request.getParameter("category")) ? "selected" : "" %>>Script</option>
            <option value="Autre" <%= "Autre".equals(request.getParameter("category")) ? "selected" : "" %>>Autre</option>
        </select>
 
        <label for="author">Auteur</label>
        <input type="text" id="author" name="author" placeholder="Votre pseudo"
               value="<%= request.getParameter("author") != null ? request.getParameter("author") : "" %>">
 
        <label for="description">Description</label>
        <textarea id="description" name="description"
            placeholder="Décrivez votre mod en quelques phrases..."><%= request.getParameter("description") != null ? request.getParameter("description") : "" %></textarea>
 
        <div class="button-group">
            <button type="submit" class="btn-submit">Soumettre le mod</button>
            <a href="<%= request.getContextPath() %>/mods" class="btn-back">Retour</a>
        </div>
    </form>
    
    <%-- Section d'action après soumission --%>
    <% if (message != null) { %>
        <div class="action-section">
            <a href="<%= request.getContextPath() %>/mods" class="btn-view-mods">
                Voir la liste des mods maintenant
            </a>
        </div>
    <% } %>
</div>
</body>
</html>