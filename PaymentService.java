// Experiment 04 - Spring Java Configuration
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.fullstack.exp04")
public class AppConfig {
    // Spring will auto-detect all @Component, @Service, @Repository beans
}
