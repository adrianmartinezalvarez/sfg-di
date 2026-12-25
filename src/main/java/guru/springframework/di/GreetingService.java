package guru.springframework.di;

import java.util.Locale;
import java.util.Map;

final class GreetingService {
    @FunctionalInterface
    interface Greeting {
        String forName(String name);
    }

    private final Map<String, Greeting> greetings;

    GreetingService(Map<String, Greeting> greetings) {
        this.greetings = Map.copyOf(greetings);
    }

    String render(String... arguments) {
        if (arguments.length == 0) {
            return render("en", "World");
        }
        if (arguments.length != 2) {
            throw new IllegalArgumentException("Use a language code and one quoted name");
        }
        var greeting = greetings.get(arguments[0].toLowerCase(Locale.ROOT));
        if (greeting == null) {
            throw new IllegalArgumentException("Unknown language code");
        }
        String raw = arguments[1];
        String name = raw.strip();
        if (name.isEmpty() || name.length() > 80 || raw.codePoints().anyMatch(GreetingService::isControlOrBreak)) {
            throw new IllegalArgumentException("Use a printable name of 1–80 characters");
        }
        return greeting.forName(name);
    }

    private static boolean isControlOrBreak(int codePoint) {
        int type = Character.getType(codePoint);
        return Character.isISOControl(codePoint)
                || type == Character.LINE_SEPARATOR || type == Character.PARAGRAPH_SEPARATOR;
    }
}
