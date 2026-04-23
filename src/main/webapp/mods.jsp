<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ac.esi.gameverseacademy.model.Mod" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GameVerse Academy — Catalogue des Mods</title>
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
            max-width: 1400px;
            margin: 0 auto;
            padding: 40px 20px;
        }

        /* Header */
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 2px solid rgba(74, 144, 217, 0.3);
            flex-wrap: wrap;
            gap: 15px;
        }

        h1 {
            color: #4A90D9;
            font-size: 32px;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 20px;
            background: rgba(255, 255, 255, 0.1);
            padding: 10px 20px;
            border-radius: 50px;
        }

        .user-info span {
            color: #4A90D9;
            font-weight: bold;
        }

        /* Boutons */
        .btn {
            background: linear-gradient(135deg, #4A90D9 0%, #357ABD 100%);
            color: white;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            border: none;
            cursor: pointer;
            transition: all 0.3s ease;
            display: inline-flex;
            align-items: center;
            gap: 8px;
            font-size: 14px;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(74, 144, 217, 0.3);
        }

        .btn-danger {
            background: linear-gradient(135deg, #dc3545 0%, #c82333 100%);
        }

        .btn-success {
            background: linear-gradient(135deg, #28a745 0%, #218838 100%);
        }

        .btn-group {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }

        /* Filtres */
        .filters {
            background: rgba(255, 255, 255, 0.05);
            padding: 20px;
            border-radius: 15px;
            margin-bottom: 30px;
        }

        .filters form {
            display: flex;
            gap: 15px;
            align-items: flex-end;
            flex-wrap: wrap;
        }

        .filter-group {
            flex: 1;
            min-width: 200px;
        }

        .filter-group label {
            display: block;
            margin-bottom: 5px;
            color: #aaa;
            font-size: 12px;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .filter-group select {
            width: 100%;
            padding: 10px;
            border-radius: 8px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            background: rgba(0, 0, 0, 0.3);
            color: white;
            font-size: 14px;
        }

        .filter-group select option {
            background: #1A1A2E;
        }

        /* Tableau */
        .table-container {
            background: rgba(255, 255, 255, 0.05);
            border-radius: 15px;
            overflow-x: auto;
            backdrop-filter: blur(10px);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th {
            background: rgba(74, 144, 217, 0.3);
            color: white;
            padding: 15px;
            text-align: left;
            font-weight: 600;
            font-size: 14px;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        td {
            padding: 15px;
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            color: #e0e0e0;
        }

        tr:hover {
            background: rgba(255, 255, 255, 0.05);
        }

        .price {
            font-size: 18px;
            font-weight: bold;
            color: #4CAF50;
        }

        .empty {
            text-align: center;
            padding: 60px 20px;
            background: rgba(255, 255, 255, 0.05);
            border-radius: 15px;
        }

        .empty p {
            margin-bottom: 20px;
            color: #aaa;
        }

        /* Modal */
        .modal {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.8);
            z-index: 1000;
            justify-content: center;
            align-items: center;
        }

        .modal-content {
            background: #1A1A2E;
            padding: 30px;
            border-radius: 15px;
            max-width: 500px;
            width: 90%;
            border: 1px solid rgba(74, 144, 217, 0.3);
        }

        .modal-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }

        .modal-header h2 {
            color: #4A90D9;
        }

        .close {
            cursor: pointer;
            font-size: 28px;
            color: #aaa;
        }

        .close:hover {
            color: #fff;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #aaa;
            font-size: 14px;
        }

        .form-group select {
            width: 100%;
            padding: 10px;
            border-radius: 8px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            background: rgba(0, 0, 0, 0.3);
            color: white;
            font-size: 14px;
        }

        .mod-details {
            background: rgba(74, 144, 217, 0.1);
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 20px;
        }

        .final-price {
            font-size: 24px;
            font-weight: bold;
            color: #4CAF50;
            text-align: center;
            margin: 15px 0;
        }

        @media (max-width: 768px) {
            .container {
                padding: 20px;
            }
            
            .header {
                flex-direction: column;
                align-items: flex-start;
            }
            
            th, td {
                padding: 10px;
                font-size: 12px;
            }
            
            .btn {
                padding: 6px 12px;
                font-size: 12px;
            }
        }
    </style>
</head>
<body>

<div class="container">
    <!-- HEADER -->
    <div class="header">
        <h1>🎮 GameVerse Academy</h1>
        <div class="user-info">
            <span>👤 <%= session.getAttribute("user") != null ? session.getAttribute("user") : "Visiteur" %></span>
            <div class="btn-group">
                <a href="<%= request.getContextPath() %>/ModSubmitController" class="btn">➕ Ajouter un Mod</a>
                <a href="<%= request.getContextPath() %>/payments" class="btn">💳 Mes Paiements</a>
                <form action="<%= request.getContextPath() %>/LogoutController" method="post" style="display: inline;">
                    <button type="submit" class="btn btn-danger">🚪 Déconnexion</button>
                </form>
            </div>
        </div>
    </div>

    <!-- FILTRES -->
    <div class="filters">
        <form method="get" action="<%= request.getContextPath() %>/mods">
            <div class="filter-group">
                <label>🎯 Filtrer par catégorie</label>
                <select name="category">
                    <option value="">Toutes les catégories</option>
                    <option value="Graphics">Graphics</option>
                    <option value="Gameplay">Gameplay</option>
                    <option value="Characters">Characters</option>
                    <option value="UI">UI</option>
                </select>
            </div>
            <div class="filter-group">
                <label>&nbsp;</label>
                <button type="submit" class="btn">🔍 Filtrer</button>
            </div>
        </form>
    </div>

    <!-- LISTE DES MODS -->
    <div class="table-container">
        <%
            List<Mod> mods = (List<Mod>) request.getAttribute("mods");
            
            if (mods != null && !mods.isEmpty()) {
        %>
            <table>
                <thead>
                    <tr>
                        <th>Titre</th>
                        <th>Catégorie</th>
                        <th>Auteur</th>
                        <th>Description</th>
                        <th>Prix</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Mod mod : mods) { %>
                        <tr>
                            <td><strong><%= mod.getTitle() != null ? mod.getTitle() : "Sans titre" %></strong></td>
                            <td><%= mod.getCategory() != null ? mod.getCategory() : "Non catégorisé" %></td>
                            <td><%= mod.getAuthor() != null ? mod.getAuthor() : "Anonyme" %></td>
                            <td><%= mod.getDescription() != null && mod.getDescription().length() > 100 ? 
                                    mod.getDescription().substring(0, 100) + "..." : 
                                    (mod.getDescription() != null ? mod.getDescription() : "Aucune description") %></td>
                            <td class="price"><%= mod.getPrice() %> €</td>
                            <td>
                                <button onclick="openPurchaseModal(<%= mod.getId() %>, '<%= mod.getTitle() %>', <%= mod.getPrice() %>)" 
                                        class="btn btn-success">
                                    💳 Acheter
                                </button>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <div class="empty">
                <p>😕 Aucun mod disponible</p>
                <p>📝 Soyez le premier à <a href="<%= request.getContextPath() %>/ModSubmitController" style="color: #4A90D9;">ajouter un mod</a> !</p>
            </div>
        <% } %>
    </div>
</div>

<!-- MODAL POUR ACHAT -->
<div id="purchaseModal" class="modal">
    <div class="modal-content">
        <div class="modal-header">
            <h2>💳 Confirmation d'achat</h2>
            <span class="close" onclick="closePurchaseModal()">&times;</span>
        </div>
        
        <div class="mod-details" id="modDetails"></div>
        
        <div class="final-price" id="finalPrice"></div>
        
        <form method="post" action="<%= request.getContextPath() %>/payments">
            <input type="hidden" name="action" value="add"/>
            <input type="hidden" name="modId" id="modId"/>
            <input type="hidden" name="amount" id="amount"/>
            
            <div class="form-group">
                <label>💳 Méthode de paiement</label>
                <select name="method" required>
                    <option value="CARTE">💳 Carte bancaire</option>
                    <option value="PAYPAL">💰 PayPal</option>
                    <option value="VIREMENT">🏦 Virement</option>
                </select>
            </div>
            
            <button type="submit" class="btn btn-success" style="width: 100%;">
                ✅ Confirmer l'achat (<span id="confirmPrice"></span> €)
            </button>
        </form>
    </div>
</div>

<script>
    function openPurchaseModal(modId, modTitle, price) {
        document.getElementById('modId').value = modId;
        document.getElementById('amount').value = price;
        document.getElementById('confirmPrice').innerText = price;
        
        document.getElementById('modDetails').innerHTML = '<h3>' + modTitle + '</h3><p>ID du mod: #' + modId + '</p>';
        document.getElementById('finalPrice').innerHTML = '💰 Prix total: ' + price + ' €';
        
        document.getElementById('purchaseModal').style.display = 'flex';
    }
    
    function closePurchaseModal() {
        document.getElementById('purchaseModal').style.display = 'none';
    }
    
    window.onclick = function(event) {
        var modal = document.getElementById('purchaseModal');
        if (event.target == modal) {
            modal.style.display = 'none';
        }
    }
</script>

</body>
</html>