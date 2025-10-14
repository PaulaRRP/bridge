import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MusicaAoVivoTest {

    private Plataforma plataforma;
    private MusicaAoVivo show;

    @BeforeEach
    public void setUp() {
        plataforma = new Mobile();
        show = new MusicaAoVivo(plataforma, "Queen", "Live Aid 1985");
    }

    @Test
    public void testShowCriadoCorretamente() {
        assertNotNull(show);
        assertEquals("Queen", show.getArtista());
    }

    @Test
    public void testGetTipo() {
        assertEquals("Música Ao Vivo", show.getTipo());
    }

    @Test
    public void testAssistirNaoLancaExcecao() {
        assertDoesNotThrow(() -> show.assistir());
    }

    @Test
    public void testPausarConteudo() {
        assertDoesNotThrow(() -> show.pausarConteudo());
    }

    @Test
    public void testMudarQualidade() {
        assertDoesNotThrow(() -> show.mudarQualidade("4K HDR"));
    }

    @Test
    public void testShowComDiferentesPlataformas() {
        MusicaAoVivo showTV = new MusicaAoVivo(new SmartTV(), "Metallica", "S&M2");
        MusicaAoVivo showMobile = new MusicaAoVivo(new Mobile(), "Metallica", "S&M2");

        assertEquals("Metallica", showTV.getArtista());
        assertEquals("Metallica", showMobile.getArtista());
        assertNotSame(showTV, showMobile);
    }
}