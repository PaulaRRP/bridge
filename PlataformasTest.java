import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class PlataformasTest {

    private Plataforma smartTV;
    private Plataforma mobile;
    private Plataforma desktop;

    @BeforeEach
    public void setUp() {
        smartTV = new SmartTV();
        mobile = new Mobile();
        desktop = new Desktop();
    }

    @Test
    public void testSmartTVGetNome() {
        assertEquals("Smart TV", smartTV.getNomePlataforma());
    }

    @Test
    public void testMobileGetNome() {
        assertEquals("Mobile", mobile.getNomePlataforma());
    }

    @Test
    public void testDesktopGetNome() {
        assertEquals("Desktop", desktop.getNomePlataforma());
    }

    @Test
    public void testSmartTVNaoRetornaNulo() {
        assertNotNull(smartTV.getNomePlataforma());
    }

    @Test
    public void testMetodosNaoLancamExcecao() {
        assertDoesNotThrow(() -> {
            smartTV.reproduzir("Teste");
            smartTV.pausar();
            smartTV.ajustarQualidade("1080p");
        });
    }

    @Test
    public void testTodasPlataformasInstanciadas() {
        assertNotNull(smartTV);
        assertNotNull(mobile);
        assertNotNull(desktop);
    }
}