// Experiment 04 - Spring Dependency Injection
// Student: Pradeep Teja | Roll No: 2400080051

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public String processPayment(double amount) {
        return "Payment of Rs." + amount + " processed.";
    }
}
