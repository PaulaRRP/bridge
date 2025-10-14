import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class FilmeTest {

    private Plataforma plataforma;
    private Filme filme;

    @BeforeEach
    public void setUp() {
        plataforma = new SmartTV();
        filme = new Filme(plataforma, "Retrato de uma jovem em chamas", 136);
    }

    @Test
    public void testFilmeCriadoCorretamente() {
        assertNotNull(filme);
        assertEquals("Retrato de uma jovem em chamas", filme.getTitulo());
    }

    @Test
    public void testGetTipo() {
        assertEquals("Filme", filme.getTipo());
    }

    @Test
    public void testAssistirNaoLancaExcecao() {
        assertDoesNotThrow(() -> filme.assistir());
    }

    @Test
    public void testPausarConteudo() {
        assertDoesNotThrow(() -> filme.pausarConteudo());
    }

    @Test
    public void testMudarQualidade() {
        assertDoesNotThrow(() -> filme.mudarQualidade("4K"));
    }

    @Test
    public void testFilmeComDiferentesPlataformas() {
        Filme filmeTV = new Filme(new SmartTV(), "Castelo Animado", 169);
        Filme filmeMobile = new Filme(new Mobile(), "Castelo Animado", 169);

        assertEquals("Castelo Animado", filmeTV.getTitulo());
        assertEquals("Castelo Animado", filmeMobile.getTitulo());
        assertNotSame(filmeTV, filmeMobile);
    }
}