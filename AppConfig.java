// Experiment 04 - Spring Dependency Injection - Setter Injection
// Student: Pradeep Teja | Roll No: 2400080051

import org.springframework.stereotype.Component;

@Component
public class EmailService {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
