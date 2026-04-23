<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GameVerse Academy — Ajouter un Mod</title>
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
        }

        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 40px 20px;
        }

        h1 {
            color: #4A90D9;
            margin-bottom: 30px;
            text-align: center;
        }

        .form-card {
            background: rgba(255, 255, 255, 0.05);
            border-radius: 15px;
            padding: 30px;
            backdrop-filter: blur(10px);
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #aaa;
            font-size: 14px;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .form-group label.required:after {
            content: " *";
            color: #dc3545;
        }

        .form-group input, 
        .form-group select, 
        .form-group textarea {
            width: 100%;
            padding: 12px 15px;
            border-radius: 8px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            background: rgba(0, 0, 0, 0.3);
            color: white;
            font-size: 14px;
            transition: all 0.3s ease;
        }

        .form-group input:focus, 
        .form-group select:focus, 
        .form-group textarea:focus {
            outline: none;
            border-color: #4A90D9;
            box-shadow: 0 0 10px rgba(74, 144, 217, 0.3);
        }

        .form-group textarea {
            resize: vertical;
            min-height: 100px;
        }

        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .btn {
            background: linear-gradient(135deg, #4A90D9 0%, #357ABD 100%);
            color: white;
            padding: 12px 30px;
            border-radius: 8px;
            border: none;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s ease;
            width: 100%;
            font-size: 16px;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(74, 144, 217, 0.3);
        }

        .btn-secondary {
            background: linear-gradient(135deg, #6c757d 0%, #5a6268 100%);
            margin-top: 10px;
        }

        .message {
            padding: 15px 20px;
            margin-bottom: 20px;
            border-radius: 10px;
            animation: slideDown 0.5s ease;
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
            border-left: 4px solid #28a745;
            color: #28a745;
        }

        .message.error {
            background: rgba(220, 53, 69, 0.2);
            border-left: 4px solid #dc3545;
            color: #dc3545;
        }

        .help-text {
            font-size: 12px;
            color: #888;
            margin-top: 5px;
        }

        .price-input-group {
            position: relative;
        }

        .price-input-group:before {
            content: "€";
            position: absolute;
            right: 15px;
            top: 50%;
            transform: translateY(-50%);
            color: #4CAF50;
            font-weight: bold;
        }

        .price-input-group input {
            padding-right: 35px;
        }

        hr {
            border-color: rgba(255, 255, 255, 0.1);
            margin: 20px 0;
        }

        @media (max-width: 768px) {
            .form-row {
                grid-template-columns: 1fr;
                gap: 0;
            }
            
            .form-card {
                padding: 20px;
            }
        }
    </style>
</head>
<body>

<div class="container">
    <h1>🎮 Ajouter un nouveau Mod</h1>
    
    <div class="form-card">
        
        <!-- Affichage des messages -->
        <%
            String message = (String) request.getAttribute("message");
            String error = (String) request.getAttribute("error");
            
            if (message != null) {
        %>
            <div class="message success">
                <%= message %>
            </div>
        <%
            }
            
            if (error != null) {
        %>
            <div class="message error">
                <%= error %>
            </div>
        <%
            }
        %>
        
        <!-- Formulaire d'ajout de mod -->
        <form method="post" action="<%= request.getContextPath() %>/ModSubmitController">
            
            <div class="form-group">
                <label class="required">📝 Titre du mod</label>
                <input type="text" name="title" required 
                       value="<%= request.getAttribute("title") != null ? request.getAttribute("title") : "" %>"
                       placeholder="Ex: Ultimate Graphics Enhancement">
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label class="required">🎯 Catégorie</label>
                    <select name="category" required>
                        <option value="">Sélectionnez une catégorie</option>
                        <option value="Gameplay" <%= "Gameplay".equals(request.getAttribute("category")) ? "selected" : "" %>>Gameplay</option>
                        <option value="Graphics" <%= "Graphics".equals(request.getAttribute("category")) ? "selected" : "" %>>Graphics</option>
                        <option value="UI" <%= "UI".equals(request.getAttribute("category")) ? "selected" : "" %>>UI</option>
                        <option value="Characters" <%= "Characters".equals(request.getAttribute("category")) ? "selected" : "" %>>Characters</option>
                        <option value="Maps" <%= "Maps".equals(request.getAttribute("category")) ? "selected" : "" %>>Maps</option>
                        <option value="Audio" <%= "Audio".equals(request.getAttribute("category")) ? "selected" : "" %>>Audio</option>
                        <option value="Tools" <%= "Tools".equals(request.getAttribute("category")) ? "selected" : "" %>>Tools</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label class="required">💰 Prix (€)</label>
                    <div class="price-input-group">
                        <input type="number" step="0.01" min="0" max="999.99" 
                               name="price" required 
                               value="<%= request.getAttribute("price") != null ? request.getAttribute("price") : "29.99" %>"
                               placeholder="29.99">
                    </div>
                    <div class="help-text">Prix en euros (0 = gratuit)</div>
                </div>
            </div>
            
            <div class="form-group">
                <label>👤 Auteur</label>
                <input type="text" name="author" 
                       value="<%= request.getAttribute("author") != null ? request.getAttribute("author") : session.getAttribute("user") %>"
                       placeholder="Votre nom ou pseudo">
                <div class="help-text">Laissez vide pour utiliser votre email</div>
            </div>
            
            <div class="form-group">
                <label class="required">📄 Description</label>
                <textarea name="description" required placeholder="Décrivez votre mod en détail..."><%= request.getAttribute("description") != null ? request.getAttribute("description") : "" %></textarea>
                <div class="help-text">Décrivez les fonctionnalités, les prérequis, etc.</div>
            </div>
            
            <hr>
            
            <h3 style="color: #aaa; font-size: 16px; margin-bottom: 15px;">📋 Informations complémentaires (optionnelles)</h3>
            
            <div class="form-row">
                <div class="form-group">
                    <label>🏢 Développeur</label>
                    <input type="text" name="developer" placeholder="Nom du développeur">
                </div>
                
                <div class="form-group">
                    <label>📢 Éditeur</label>
                    <input type="text" name="publisher" placeholder="Nom de l'éditeur">
                </div>
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label>🖥️ Plateforme</label>
                    <select name="platform">
                        <option value="">Toutes plateformes</option>
                        <option value="PC">PC</option>
                        <option value="PlayStation">PlayStation</option>
                        <option value="Xbox">Xbox</option>
                        <option value="Nintendo">Nintendo</option>
                        <option value="Mac">Mac</option>
                        <option value="Linux">Linux</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label>📅 Date de sortie</label>
                    <input type="text" name="releaseDate" placeholder="Ex: 2024 ou 15 Mars 2024">
                </div>
            </div>
            
            <div class="form-group">
                <label>⭐ Metacritic</label>
                <input type="number" name="metacritic" min="0" max="100" placeholder="Note Metacritic (0-100)">
            </div>
            
            <hr>
            
            <button type="submit" class="btn">🚀 Publier le mod</button>
            
            <a href="<%= request.getContextPath() %>/mods">
                <button type="button" class="btn btn-secondary">← Annuler et retourner aux mods</button>
            </a>
            
        </form>
    </div>
</div>

</body>
</html>