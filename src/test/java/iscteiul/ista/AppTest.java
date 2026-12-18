package iscteiul.ista;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Teste da classe App (o ponto de entrada do jogo).
 * <p>
 * Migrado de JUnit 3 ({@code junit.framework.TestCase}) para JUnit Jupiter, a biblioteca
 * declarada no pom.xml: com JUnit 3 os testes não compilavam e o {@code mvn package} falhava.
 */
class AppTest {

    @Test
    @DisplayName("O jogo arranca e termina com o comando 'desisto'")
    void appStartsAndQuits() {
        InputStream originalIn = System.in;
        try {
            System.setIn(new ByteArrayInputStream("estado\ndesisto\n".getBytes(StandardCharsets.UTF_8)));
            assertDoesNotThrow(() -> App.main(new String[0]));
        } finally {
            System.setIn(originalIn);
        }
    }
}
