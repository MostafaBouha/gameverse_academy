package ma.ac.esi.gameverseacademy.model;

import java.sql.Timestamp;

public class Payment {

    private int id;
    private String userEmail;
    private int modId;
    private double amount;
    private String method;
    private Timestamp paymentDate;
    private String status; // PENDING, COMPLETED, FAILED
    private String transactionId;

    // Constructeurs
    public Payment() {}

    public Payment(String userEmail, int modId, double amount, String method) {
        this.userEmail = userEmail;
        this.modId = modId;
        this.amount = amount;
        this.method = method;
        this.status = "COMPLETED";
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public int getModId() { return modId; }
    public void setModId(int modId) { this.modId = modId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Timestamp getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Timestamp paymentDate) { this.paymentDate = paymentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", userEmail='" + userEmail + "', modId=" + modId + 
               ", amount=" + amount + ", method='" + method + "', status='" + status + "'}";
    }
}