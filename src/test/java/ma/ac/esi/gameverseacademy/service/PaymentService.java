package ma.ac.esi.gameverseacademy.service;

import ma.ac.esi.gameverseacademy.model.Payment;
import ma.ac.esi.gameverseacademy.repository.PaymentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PaymentService {

    private PaymentRepository repository = new PaymentRepository();

    
    public boolean addPayment(Payment payment) {
        // Validation
        if (payment.getUserEmail() == null || payment.getUserEmail().trim().isEmpty()) {
            System.err.println("Email utilisateur requis");
            return false;
        }
        
        if (payment.getModId() <= 0) {
            System.err.println("ID du mod invalide");
            return false;
        }
        
        if (payment.getAmount() <= 0) {
            System.err.println("Montant invalide");
            return false;
        }
        
        // Générer un ID de transaction unique
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        
        // Définir le statut par défaut
        if (payment.getStatus() == null) {
            payment.setStatus("COMPLETED");
        }
        
        return repository.insert(payment);
    }

    
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }
    
    public Payment getPaymentById(int id) {
        if (id <= 0) {
            return null;
        }
        return repository.findById(id);
    }
    
    public List<Payment> getPaymentsByUser(String userEmail) {
        if (userEmail == null || userEmail.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return repository.findByUserEmail(userEmail);
    }
    
    public List<Payment> getPaymentsByMod(int modId) {
        if (modId <= 0) {
            return new ArrayList<>();
        }
        return repository.findByModId(modId);
    }
    
    public List<Payment> getPaymentsByStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return repository.findByStatus(status);
    }


    
    public boolean updatePayment(Payment payment) {
        if (payment == null || payment.getId() <= 0) {
            System.err.println("Paiement invalide pour la mise à jour");
            return false;
        }
        return repository.update(payment);
    }
    
    public boolean updatePaymentStatus(int paymentId, String status) {
        if (paymentId <= 0) {
            System.err.println("ID de paiement invalide");
            return false;
        }
        return repository.updateStatus(paymentId, status);
    }

    
    public boolean deletePayment(int id) {
        if (id <= 0) {
            System.err.println("ID invalide pour la suppression");
            return false;
        }
        return repository.delete(id);
    }
    
    public int deletePaymentsByUser(String userEmail) {
        if (userEmail == null || userEmail.trim().isEmpty()) {
            return 0;
        }
        return repository.deleteByUserEmail(userEmail);
    }
    
    public int deletePaymentsByMod(int modId) {
        if (modId <= 0) {
            return 0;
        }
        return repository.deleteByModId(modId);
    }

    
    public int getTotalPaymentsCount() {
        return repository.countAll();
    }
    
    public double getTotalRevenue() {
        return repository.getTotalAmount();
    }
}