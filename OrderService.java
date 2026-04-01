// Experiment 04 - Main entry point
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("--- Constructor Injection Demo ---");
        OrderService os = ctx.getBean(OrderService.class);
        System.out.println(os.placeOrder("Laptop", 75000.0));

        System.out.println("--- Setter Injection Demo ---");
        NotificationService ns = ctx.getBean(NotificationService.class);
        ns.notify("New order placed for Laptop");

        System.out.println("orderService scope: " + ctx.isSingleton("orderService"));
    }
}
