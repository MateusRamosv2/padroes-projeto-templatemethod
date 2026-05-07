package templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelatorioCirculacaoTest {

    @Test
    void deveRetornarAprovado() {
        RelatorioCirculacao relatorio = new RelatorioCirculacao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(98.0f); // 98%
        assertEquals("Aprovado para Integracao", relatorio.verificarAprovacao());
    }

    @Test
    void deveRetornarReprovado() {
        RelatorioCirculacao relatorio = new RelatorioCirculacao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(97.5f); // 97.5%
        assertEquals("Reprovado - Baixa Qualidade", relatorio.verificarAprovacao());
    }

    @Test
    void deveRetornarSumario() {
        RelatorioCirculacao relatorio = new RelatorioCirculacao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(99.0f);
        relatorio.setAnalistaResponsavel("Evaldo");
        relatorio.setIdRelatorio(205);

        assertEquals("RelatorioMalhaFerroviaria{id=205, analista='Evaldo', status=Aprovado para Integracao}", relatorio.gerarSumario());
    }
}