package ma.ac.esi.gameverseacademy.repository;

import ma.ac.esi.gameverseacademy.model.Payment;
import ma.ac.esi.gameverseacademy.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    
    /**
     * Insère un nouveau paiement dans la base
     * @param payment Le paiement à insérer
     * @return true si l'insertion a réussi, false sinon
     */
    public boolean insert(Payment payment) {
        String sql = "INSERT INTO payments (user_email, mod_id, amount, method, status, transaction_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, payment.getUserEmail());
            ps.setInt(2, payment.getModId());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getMethod());
            ps.setString(5, payment.getStatus() != null ? payment.getStatus() : "COMPLETED");
            ps.setString(6, payment.getTransactionId());

            int affectedRows = ps.executeUpdate();
            
            if (affectedRows > 0) {
                // Récupérer l'ID généré automatiquement
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        payment.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'insertion du paiement: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    
    /**
     * Récupère tous les paiements
     * @return Liste de tous les paiements
     */
    public List<Payment> findAll() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments ORDER BY payment_date DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                payments.add(mapResultSetToPayment(rs));
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la récupération des paiements: " + e.getMessage());
            e.printStackTrace();
        }

        return payments;
    }

    /**
     * Récupère un paiement par son ID
     * @param id L'identifiant du paiement
     * @return Le paiement trouvé ou null
     */
    public Payment findById(int id) {
        String sql = "SELECT * FROM payments WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPayment(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la recherche du paiement ID " + id + ": " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Récupère tous les paiements d'un utilisateur
     * @param userEmail L'email de l'utilisateur
     * @return Liste des paiements de l'utilisateur
     */
    public List<Payment> findByUserEmail(String userEmail) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE user_email = ? ORDER BY payment_date DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userEmail);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    payments.add(mapResultSetToPayment(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la récupération des paiements pour " + userEmail + ": " + e.getMessage());
            e.printStackTrace();
        }

        return payments;
    }

    /**
     * Récupère tous les paiements pour un mod spécifique
     * @param modId L'identifiant du mod
     * @return Liste des paiements pour ce mod
     */
    public List<Payment> findByModId(int modId) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE mod_id = ? ORDER BY payment_date DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, modId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    payments.add(mapResultSetToPayment(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la récupération des paiements pour le mod " + modId + ": " + e.getMessage());
            e.printStackTrace();
        }

        return payments;
    }

    /**
     * Récupère les paiements par statut
     * @param status Le statut (PENDING, COMPLETED, FAILED)
     * @return Liste des paiements avec ce statut
     */
    public List<Payment> findByStatus(String status) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE status = ? ORDER BY payment_date DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    payments.add(mapResultSetToPayment(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la récupération des paiements avec statut " + status + ": " + e.getMessage());
            e.printStackTrace();
        }

        return payments;
    }

    
    /**
     * Met à jour un paiement existant
     * @param payment Le paiement avec les nouvelles valeurs
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean update(Payment payment) {
        String sql = "UPDATE payments SET user_email = ?, mod_id = ?, amount = ?, method = ?, " +
                     "status = ?, transaction_id = ? WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, payment.getUserEmail());
            ps.setInt(2, payment.getModId());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getMethod());
            ps.setString(5, payment.getStatus());
            ps.setString(6, payment.getTransactionId());
            ps.setInt(7, payment.getId());

            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la mise à jour du paiement ID " + payment.getId() + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Met à jour seulement le statut d'un paiement
     * @param id L'identifiant du paiement
     * @param status Le nouveau statut
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE payments SET status = ? WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la mise à jour du statut: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    
    /**
     * Supprime un paiement par son ID
     * @param id L'identifiant du paiement à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM payments WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression du paiement ID " + id + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Supprime tous les paiements d'un utilisateur
     * @param userEmail L'email de l'utilisateur
     * @return Le nombre de paiements supprimés
     */
    public int deleteByUserEmail(String userEmail) {
        String sql = "DELETE FROM payments WHERE user_email = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userEmail);
            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression des paiements pour " + userEmail + ": " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Supprime tous les paiements d'un mod
     * @param modId L'identifiant du mod
     * @return Le nombre de paiements supprimés
     */
    public int deleteByModId(int modId) {
        String sql = "DELETE FROM payments WHERE mod_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, modId);
            return ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la suppression des paiements pour le mod " + modId + ": " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    
    /**
     * Convertit un ResultSet en objet Payment
     */
    private Payment mapResultSetToPayment(ResultSet rs) throws SQLException {
        Payment payment = new Payment();
        payment.setId(rs.getInt("id"));
        payment.setUserEmail(rs.getString("user_email"));
        payment.setModId(rs.getInt("mod_id"));
        payment.setAmount(rs.getDouble("amount"));
        payment.setMethod(rs.getString("method"));
        payment.setPaymentDate(rs.getTimestamp("payment_date"));
        payment.setStatus(rs.getString("status"));
        payment.setTransactionId(rs.getString("transaction_id"));
        return payment;
    }

    /**
     * Compte le nombre total de paiements
     * @return Le nombre total de paiements
     */
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM payments";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors du comptage: " + e.getMessage());
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Calcule le montant total des paiements
     * @return Le montant total
     */
    public double getTotalAmount() {
        String sql = "SELECT SUM(amount) FROM payments WHERE status = 'COMPLETED'";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors du calcul du montant total: " + e.getMessage());
            e.printStackTrace();
        }

        return 0.0;
    }
}