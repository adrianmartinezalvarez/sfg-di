# Dependency injection lab

Switch between English and Spanish greetings without putting language-specific logic into the caller. This is a small, executable example of constructor injection and Spring's support for collections of named beans.

## Try it in a minute

Use JDK 21 and Maven 3.9+ from this directory. The first build downloads artifacts from Maven Central.

```sh
mvn verify
java -jar target/sfg-di-0.0.1-SNAPSHOT.jar
java -jar target/sfg-di-0.0.1-SNAPSHOT.jar es "Sofía"
```

| Arguments | Result |
| --- | --- |
| None | `Hello, World!` |
| `es "Sofía"` | `¡Hola, Sofía!` |
| `en "Alex Lee"` | `Hello, Alex Lee!` |
| `fr Alex` | Two-line guidance on standard error, exit code 2 |

Names must occupy one line. ASCII controls and Unicode line and paragraph separators are rejected before trimming. Invalid arguments never print a stack trace or echo the submitted name.

No server, database, API key or background service is needed. The process closes its Spring context after printing one greeting. Use a fictional name when demonstrating the command in a recorded terminal.

## Follow the wiring

1. [GreetingLab](src/main/java/guru/springframework/di/GreetingLab.java) registers two implementations of the same functional interface. Their bean names are language codes.
2. Spring constructs [GreetingService](src/main/java/guru/springframework/di/GreetingService.java) with a map keyed by those names. The service takes a defensive copy.
3. The service accepts a language and a single name, trims the name and checks the input before calling the selected implementation.

To add a language, register another named bean and extend the integration test. The dispatcher can remain unchanged. Try replacing the injected map in a unit test to see why the service needs no Spring imports.

## Checks and maintenance

- `mvn test` runs [unit and context tests](src/test/java/guru/springframework/di/GreetingServiceTest.java), covering a replacement dependency, both real beans and invalid input.
- `mvn verify` also packages the executable jar and runs PMD on production and test sources. Reports are under `target/`.
- The [workflow](.github/workflows/monthly-security.yml) runs actionlint and Maven verification on pull requests and pushes to `master`. Scheduled reviews use Gitleaks, Semgrep and Trivy. Dependabot checks Maven and workflow dependencies monthly.
- For compiler errors, compare `mvn -v` with `java -version`. Both should select JDK 21. A missing artifact on an offline machine requires a connected build first.

The original Spring Framework Guru course exercises remain on their lesson branches. This default branch uses the Spring Boot 4.2.1 dependency platform and Spring Context directly.
