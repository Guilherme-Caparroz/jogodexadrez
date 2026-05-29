import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class XadrezTest {

    @Test
    public void testarCriacaoObjetos() {

        Peca peca = new Peca();
        Tabuleiro tabuleiro = new Tabuleiro();

        Rei rei = new Rei();
        Rainha rainha = new Rainha();
        Torre torre = new Torre();
        Bispo bispo = new Bispo();
        Cavalo cavalo = new Cavalo();
        Peao peao = new Peao();

        assertNotNull(peca);
        assertNotNull(tabuleiro);

        assertNotNull(rei);
        assertNotNull(rainha);
        assertNotNull(torre);
        assertNotNull(bispo);
        assertNotNull(cavalo);
        assertNotNull(peao);
    }
}