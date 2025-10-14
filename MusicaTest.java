import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MusicaTest {

    private Plataforma plataforma;
    private Musica musica;

    @BeforeEach
    public void setUp() {
        plataforma = new Mobile();
        musica = new Musica(plataforma, "Aurora", "Dreams");
    }

    @Test
    public void testMusicaCriadaCorretamente() {
        assertNotNull(musica);
        assertEquals("Aurora", musica.getArtista());
    }

    @Test
    public void testGetTipo() {
        assertEquals("Música", musica.getTipo());
    }

    @Test
    public void testAssistirNaoLancaExcecao() {
        assertDoesNotThrow(() -> musica.assistir());
    }

    @Test
    public void testPausarConteudo() {
        assertDoesNotThrow(() -> musica.pausarConteudo());
    }

    @Test
    public void testMudarQualidade() {
        assertDoesNotThrow(() -> musica.mudarQualidade("4K HDR"));
    }

    @Test
    public void testShowComDiferentesPlataformas() {
        Musica showTV = new Musica(new SmartTV(), "Aurora", "Everything Matters");
        Musica showMobile = new Musica(new Mobile(), "Aurora", "Everything Matters");

        assertEquals("Aurora", showTV.getArtista());
        assertEquals("Aurora", showMobile.getArtista());
        assertNotSame(showTV, showMobile);
    }
}