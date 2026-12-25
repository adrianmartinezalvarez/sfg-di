package guru.springframework.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration(proxyBeanMethods = false)
@Import(GreetingService.class)
public class GreetingLab {

    @Bean("en")
    GreetingService.Greeting english() {
        return name -> "Hello, " + name + "!";
    }

    @Bean("es")
    GreetingService.Greeting spanish() {
        return name -> "¡Hola, " + name + "!";
    }

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(GreetingLab.class)) {
            String message = context.getBean(GreetingService.class).render(args);
            System.out.println(message);
        }
    }
}
