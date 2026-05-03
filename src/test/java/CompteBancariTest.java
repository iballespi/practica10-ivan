import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompteBancariTest {

    private CompteBancari compte;

    @BeforeEach
    void setUp() {
        compte = new CompteBancari("Alice", "ES0000000000000000000000", 100.0);
    }

    @Test
    void creacioCorrecta() {
        CompteBancari c = new CompteBancari("Joan", "ES2100000000000000000000", 50.0);
        assertEquals("Joan", c.getTitular());
        assertEquals("ES2100000000000000000000", c.getIban());
        assertEquals(50.0, c.getSaldo());
    }

    @Test
    void errorsDeValidacio() {
        assertThrows(IllegalArgumentException.class, () -> new CompteBancari(null, "ES", 0));
        assertThrows(IllegalArgumentException.class, () -> new CompteBancari("", "ES", 0));
        assertThrows(IllegalArgumentException.class, () -> new CompteBancari("Titular", null, 0));
        assertThrows(IllegalArgumentException.class, () -> new CompteBancari("Titular", "", 0));
        assertThrows(IllegalArgumentException.class, () -> new CompteBancari("Titular", "ES", -10));
    }

    @Test
    void ingressarCorrectament() {
        compte.ingressar(50.0);
        assertEquals(150.0, compte.getSaldo());
    }

    @Test
    void retirarCorrectament() {
        compte.retirar(30.0);
        assertEquals(70.0, compte.getSaldo());
    }

    @Test
    void retiradaSaldoInsuficient() {
        assertThrows(IllegalArgumentException.class, () -> compte.retirar(200.0));
    }
}
