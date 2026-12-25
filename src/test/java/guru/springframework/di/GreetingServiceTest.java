package guru.springframework.di;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GreetingServiceTest {
    private final GreetingService service = new GreetingService(Map.of("en", name -> "Test " + name));

    @Test
    void constructorAcceptsAnAlternativeWithoutSpring() {
        assertEquals("Test Alex", service.render("EN", " Alex "));
    }

    @Test
    void springInjectsBothNamedBeans() {
        try (var context = new AnnotationConfigApplicationContext(GreetingLab.class)) {
            var wired = context.getBean(GreetingService.class);
            assertEquals("Hello, World!", wired.render());
            assertEquals("¡Hola, Sofía!", wired.render("es", "Sofía"));
        }
    }

    @Test
    void rejectsAmbiguousOrUnsafeInput() {
        assertThrows(IllegalArgumentException.class, () -> service.render("en"));
        assertThrows(IllegalArgumentException.class, () -> service.render("xx", "Alex"));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "  "));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "A\nB"));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "A\u2028B"));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "A\u2029B"));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "A\n"));
        assertThrows(IllegalArgumentException.class, () -> service.render("en", "a".repeat(81)));
    }
}
