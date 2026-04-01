// Experiment 04 - NotificationService with Setter Injection
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    private EmailService emailService;

    // Setter Injection (for optional dependencies)
    @Autowired
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void notify(String msg) {
        emailService.send("Alert: " + msg);
    }
}
