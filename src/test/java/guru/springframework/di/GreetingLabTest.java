package guru.springframework.di;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingLabTest {
    @Test
    void invalidInputPrintsOnlyTheReasonAndUsageToStandardError() {
        var output = new ByteArrayOutputStream();
        var errors = new ByteArrayOutputStream();
        try (var out = new PrintStream(output, true, StandardCharsets.UTF_8);
                var err = new PrintStream(errors, true, StandardCharsets.UTF_8)) {
            assertEquals(2, GreetingLab.run(new String[]{"xx", "Sample"}, out, err));
        }
        assertEquals(0, output.size());
        assertEquals("Unknown language code%nUsage: [en|es] <name> or no arguments%n".formatted(),
                errors.toString(StandardCharsets.UTF_8));
    }

    @Test
    void validInputPrintsOnlyTheGreetingToStandardOutput() {
        var output = new ByteArrayOutputStream();
        var errors = new ByteArrayOutputStream();
        try (var out = new PrintStream(output, true, StandardCharsets.UTF_8);
                var err = new PrintStream(errors, true, StandardCharsets.UTF_8)) {
            assertEquals(0, GreetingLab.run(new String[]{"es", "Alex"}, out, err));
        }
        assertEquals(0, errors.size());
        assertEquals("¡Hola, Alex!%n".formatted(), output.toString(StandardCharsets.UTF_8));
    }
}
