import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class SerieTest {

    private Plataforma plataforma;
    private Serie serie;

    @BeforeEach
    public void setUp() {
        plataforma = new Mobile();
        serie = new Serie(plataforma, "Sense8", 4, 9);
    }

    @Test
    public void testSerieCriadaCorretamente() {
        assertNotNull(serie);
        assertEquals("Sense8", serie.getTitulo());
    }

    @Test
    public void testGetTipo() {
        assertEquals("Série", serie.getTipo());
    }

    @Test
    public void testAssistirNaoLancaExcecao() {
        assertDoesNotThrow(() -> serie.assistir());
    }

    @Test
    public void testPausarConteudo() {
        assertDoesNotThrow(() -> serie.pausarConteudo());
    }

    @Test
    public void testMudarQualidade() {
        assertDoesNotThrow(() -> serie.mudarQualidade("1080p"));
    }

    @Test
    public void testSerieComDiferentesPlataformas() {
        Serie serieDesktop = new Serie(new Desktop(), "Moving", 5, 16);
        Serie serieConsole = new Serie(new SmartTV(), "Moving", 5, 16);

        assertEquals("Moving", serieDesktop.getTitulo());
        assertEquals("Moving", serieConsole.getTitulo());
        assertNotSame(serieDesktop, serieConsole);
    }
}