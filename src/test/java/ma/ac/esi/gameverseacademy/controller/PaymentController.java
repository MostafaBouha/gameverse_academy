package ma.ac.esi.gameverseacademy.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ac.esi.gameverseacademy.model.Payment;
import ma.ac.esi.gameverseacademy.service.PaymentService;
import ma.ac.esi.gameverseacademy.service.ModService;
import ma.ac.esi.gameverseacademy.model.Mod;

import java.util.List;

@WebServlet("/payments")
public class PaymentController extends HttpServlet {

    private PaymentService paymentService = new PaymentService();
    private ModService modService = new ModService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        String userEmail = (String) session.getAttribute("user");
        List<Payment> payments = paymentService.getPaymentsByUser(userEmail);
        
        req.setAttribute("payments", payments);
        
        // ⚠️ IMPORTANT: Chemin correct vers payments.jsp
        req.getRequestDispatcher("/payments.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }

        String action = req.getParameter("action");
        String userEmail = (String) session.getAttribute("user");

        try {
            if ("add".equals(action)) {
                int modId = Integer.parseInt(req.getParameter("modId"));
                Mod mod = modService.getModById(modId);
                
                if (mod == null) {
                    session.setAttribute("message", "❌ Mod non trouvé");
                    session.setAttribute("messageType", "error");
                    resp.sendRedirect(req.getContextPath() + "/mods");
                    return;
                }
                
                Payment payment = new Payment();
                payment.setUserEmail(userEmail);
                payment.setModId(modId);
                payment.setAmount(mod.getPrice());
                payment.setMethod(req.getParameter("method"));
                payment.setStatus("COMPLETED");
                
                boolean success = paymentService.addPayment(payment);
                
                if (success) {
                    session.setAttribute("message", "✅ Achat effectué ! Prix: " + mod.getPrice() + " €");
                    session.setAttribute("messageType", "success");
                } else {
                    session.setAttribute("message", "❌ Erreur lors de l'achat");
                    session.setAttribute("messageType", "error");
                }
                
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Payment payment = paymentService.getPaymentById(id);
                
                if (payment != null && payment.getUserEmail().equals(userEmail)) {
                    paymentService.deletePayment(id);
                    session.setAttribute("message", "✅ Paiement supprimé");
                    session.setAttribute("messageType", "success");
                } else {
                    session.setAttribute("message", "❌ Action non autorisée");
                    session.setAttribute("messageType", "error");
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("message", "❌ Erreur: " + e.getMessage());
            session.setAttribute("messageType", "error");
        }
        
        resp.sendRedirect(req.getContextPath() + "/payments");
    }
}