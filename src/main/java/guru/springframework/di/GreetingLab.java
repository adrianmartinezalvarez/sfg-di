package guru.springframework.di;

import java.io.PrintStream;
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
        int status = run(args, System.out, System.err);
        if (status != 0) {
            System.exit(status);
        }
    }

    static int run(String[] args, PrintStream output, PrintStream errors) {
        try (var context = new AnnotationConfigApplicationContext(GreetingLab.class)) {
            var greetings = context.getBean(GreetingService.class);
            try {
                output.println(greetings.render(args));
                return 0;
            } catch (IllegalArgumentException invalid) {
                errors.println(invalid.getMessage());
                errors.println("Usage: [en|es] <name> or no arguments");
                return 2;
            }
        }
    }
}
