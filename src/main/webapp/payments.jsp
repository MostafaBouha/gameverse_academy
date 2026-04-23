<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="ma.ac.esi.gameverseacademy.model.Payment" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GameVerse Academy — Gestion des Paiements</title>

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

        .stats {
            background: rgba(74, 144, 217, 0.2);
            padding: 10px 20px;
            border-radius: 10px;
            display: flex;
            gap: 20px;
        }

        .stat {
            text-align: center;
        }

        .stat-value {
            font-size: 24px;
            font-weight: bold;
            color: #4A90D9;
        }

        .stat-label {
            font-size: 12px;
            color: #aaa;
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

        .btn-danger:hover {
            box-shadow: 0 5px 15px rgba(220, 53, 69, 0.3);
        }

        .btn-warning {
            background: linear-gradient(135deg, #ffc107 0%, #e0a800 100%);
            color: #333;
        }

        .btn-success {
            background: linear-gradient(135deg, #28a745 0%, #218838 100%);
        }

        .btn-group {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }

        /* Messages */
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

        /* Modal pour édition */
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

        .form-group input, .form-group select {
            width: 100%;
            padding: 10px;
            border-radius: 8px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            background: rgba(0, 0, 0, 0.3);
            color: white;
            font-size: 14px;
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

        .badge {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .badge-success {
            background: rgba(40, 167, 69, 0.2);
            color: #28a745;
        }

        .badge-warning {
            background: rgba(255, 193, 7, 0.2);
            color: #ffc107;
        }

        .badge-danger {
            background: rgba(220, 53, 69, 0.2);
            color: #dc3545;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
        }

        .btn-icon {
            padding: 5px 10px;
            font-size: 12px;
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
    </style>
</head>
<body>

<div class="container">

    <!-- HEADER -->
    <div class="header">
        <h1>
            💳 Gestion des Paiements
            <span style="font-size: 18px; color: #aaa;">| CRUD complet</span>
        </h1>

        <div class="stats">
            <div class="stat">
                <div class="stat-value">${totalPayments != null ? totalPayments : 0}</div>
                <div class="stat-label">Paiements</div>
            </div>
            <div class="stat">
                <div class="stat-value">${totalSpent != null ? totalSpent : 0} €</div>
                <div class="stat-label">Total dépensé</div>
            </div>
        </div>
    </div>

    <!-- Boutons de navigation -->
    <div class="btn-group" style="margin-bottom: 20px;">
        <a href="<%= request.getContextPath() %>/mods" class="btn">
            ← Retour aux Mods
        </a>
        <button onclick="openAddModal()" class="btn btn-success">
            ➕ Ajouter un paiement
        </button>
    </div>

    <!-- AFFICHAGE DES MESSAGES -->
    <%
        String message = (String) session.getAttribute("message");
        String messageType = (String) session.getAttribute("messageType");
        
        if (message != null) {
    %>
        <div class="message <%= messageType != null ? messageType : "success" %>">
            <%= message %>
        </div>
    <%
            session.removeAttribute("message");
            session.removeAttribute("messageType");
        }
    %>

    <!-- LISTE DES PAIEMENTS -->
    <div class="table-container">
        <%
            List<Payment> payments = (List<Payment>) request.getAttribute("payments");
            
            if (payments != null && !payments.isEmpty()) {
        %>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Mod ID</th>
                        <th>Montant</th>
                        <th>Méthode</th>
                        <th>Statut</th>
                        <th>Transaction ID</th>
                        <th>Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Payment payment : payments) { %>
                        <tr>
                            <td><%= payment.getId() %></td>
                            <td><%= payment.getModId() %></td>
                            <td><strong><%= payment.getAmount() %> €</strong></td>
                            <td><%= payment.getMethod() %></td>
                            <td>
                                <%
                                    String status = payment.getStatus();
                                    String badgeClass = "badge-warning";
                                    if ("COMPLETED".equals(status)) badgeClass = "badge-success";
                                    if ("FAILED".equals(status)) badgeClass = "badge-danger";
                                %>
                                <span class="badge <%= badgeClass %>"><%= status != null ? status : "PENDING" %></span>
                            </td>
                            <td><%= payment.getTransactionId() != null ? payment.getTransactionId() : "N/A" %></td>
                            <td><%= payment.getPaymentDate() != null ? payment.getPaymentDate() : "N/A" %></td>
                            <td>
                                <div class="action-buttons">
                                    <!-- Bouton Modifier -->
                                    <button onclick="openEditModal(<%= payment.getId() %>, <%= payment.getModId() %>, <%= payment.getAmount() %>, '<%= payment.getMethod() %>', '<%= payment.getStatus() %>')" 
                                            class="btn btn-warning btn-icon">
                                        ✏️ Modifier
                                    </button>
                                    
                                    <!-- Bouton Supprimer -->
                                    <form method="post" action="<%= request.getContextPath() %>/payments" style="display: inline;">
                                        <input type="hidden" name="action" value="delete"/>
                                        <input type="hidden" name="id" value="<%= payment.getId() %>"/>
                                        <button type="submit" class="btn btn-danger btn-icon" 
                                                onclick="return confirm('Supprimer définitivement ce paiement ?')">
                                            🗑️ Supprimer
                                        </button>
                                    </form>
                                </div>
                             </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <%
            } else {
        %>
            <div class="empty">
                <p>😕 Aucun paiement trouvé</p>
                <p>💡 Vous n'avez pas encore effectué d'achat.</p>
                <a href="<%= request.getContextPath() %>/mods" class="btn">🛒 Découvrir les mods</a>
            </div>
        <%
            }
        %>
    </div>

    <!-- MODAL POUR AJOUTER UN PAIEMENT -->
    <div id="addModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h2>➕ Ajouter un paiement</h2>
                <span class="close" onclick="closeAddModal()">&times;</span>
            </div>
            <form method="post" action="<%= request.getContextPath() %>/payments">
                <input type="hidden" name="action" value="add"/>
                
                <div class="form-group">
                    <label>ID du Mod *</label>
                    <input type="number" name="modId" required placeholder="Entrez l'ID du mod"/>
                </div>
                
                <div class="form-group">
                    <label>Montant (€) *</label>
                    <input type="number" step="0.01" name="amount" required placeholder="Ex: 49.99"/>
                </div>
                
                <div class="form-group">
                    <label>Méthode de paiement *</label>
                    <select name="method" required>
                        <option value="">Sélectionnez</option>
                        <option value="CARTE">💳 Carte bancaire</option>
                        <option value="PAYPAL">💰 PayPal</option>
                        <option value="VIREMENT">🏦 Virement</option>
                        <option value="ESPECES">💵 Espèces</option>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-success" style="width: 100%;">💳 Effectuer le paiement</button>
            </form>
        </div>
    </div>

    <!-- MODAL POUR MODIFIER UN PAIEMENT -->
    <div id="editModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h2>✏️ Modifier le paiement</h2>
                <span class="close" onclick="closeEditModal()">&times;</span>
            </div>
            <form method="post" action="<%= request.getContextPath() %>/payments">
                <input type="hidden" name="action" value="update"/>
                <input type="hidden" name="id" id="editId"/>
                
                <div class="form-group">
                    <label>ID du Mod</label>
                    <input type="number" name="modId" id="editModId" readonly style="background: rgba(255,255,255,0.1);"/>
                </div>
                
                <div class="form-group">
                    <label>Montant (€) *</label>
                    <input type="number" step="0.01" name="amount" id="editAmount" required/>
                </div>
                
                <div class="form-group">
                    <label>Méthode de paiement *</label>
                    <select name="method" id="editMethod" required>
                        <option value="CARTE">💳 Carte bancaire</option>
                        <option value="PAYPAL">💰 PayPal</option>
                        <option value="VIREMENT">🏦 Virement</option>
                        <option value="ESPECES">💵 Espèces</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label>Statut *</label>
                    <select name="status" id="editStatus" required>
                        <option value="PENDING">⏳ En attente</option>
                        <option value="COMPLETED">✅ Complété</option>
                        <option value="FAILED">❌ Échoué</option>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-warning" style="width: 100%;">💾 Enregistrer les modifications</button>
            </form>
        </div>
    </div>

</div>

<script>
    // Modal Add
    function openAddModal() {
        document.getElementById('addModal').style.display = 'flex';
    }
    
    function closeAddModal() {
        document.getElementById('addModal').style.display = 'none';
    }
    
    // Modal Edit
    function openEditModal(id, modId, amount, method, status) {
        document.getElementById('editId').value = id;
        document.getElementById('editModId').value = modId;
        document.getElementById('editAmount').value = amount;
        document.getElementById('editMethod').value = method;
        document.getElementById('editStatus').value = status || 'PENDING';
        document.getElementById('editModal').style.display = 'flex';
    }
    
    function closeEditModal() {
        document.getElementById('editModal').style.display = 'none';
    }
    
    // Fermer les modals en cliquant en dehors
    window.onclick = function(event) {
        let addModal = document.getElementById('addModal');
        let editModal = document.getElementById('editModal');
        if (event.target == addModal) {
            addModal.style.display = 'none';
        }
        if (event.target == editModal) {
            editModal.style.display = 'none';
        }
    }
</script>

</body>
</html>