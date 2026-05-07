package templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelatorioManutencaoTest {

    @Test
    void deveRetornarAprovado() {
        RelatorioManutencao relatorio = new RelatorioManutencao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(90.0f); // 90%
        assertEquals("Aprovado para Integracao", relatorio.verificarAprovacao());
    }

    @Test
    void deveRetornarReprovado() {
        RelatorioManutencao relatorio = new RelatorioManutencao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(89.5f); // 89.5%
        assertEquals("Reprovado - Baixa Qualidade", relatorio.verificarAprovacao());
    }

    @Test
    void deveRetornarSumario() {
        RelatorioManutencao relatorio = new RelatorioManutencao();
        relatorio.setTotalRegistros(100.0f);
        relatorio.setRegistrosValidos(89.5f);
        relatorio.setAnalistaResponsavel("Mateus");
        relatorio.setIdRelatorio(101);

        assertEquals("RelatorioGeral{id=101, analista='Mateus', status=Reprovado - Baixa Qualidade}", relatorio.gerarSumario());
    }


    @Test
    void deveValidarGettersESetters() {
        RelatorioManutencao relatorio = new RelatorioManutencao();


        relatorio.setIdRelatorio(999);
        relatorio.setAnalistaResponsavel("Mateus");
        relatorio.setTotalRegistros(5000.0f);
        relatorio.setRegistrosValidos(4800.0f);


        assertEquals(999, relatorio.getIdRelatorio());
        assertEquals("Mateus", relatorio.getAnalistaResponsavel());
        assertEquals(5000.0f, relatorio.getTotalRegistros());
        assertEquals(4800.0f, relatorio.getRegistrosValidos());
    }


}