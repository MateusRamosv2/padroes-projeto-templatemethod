package templatemethod;

public class RelatorioCirculacao extends RelatorioDados {


    public String verificarAprovacao() {
        if (this.calcularQualidade() >= 98.0f) {
            return "Aprovado para Integracao";
        } else {
            return "Reprovado - Baixa Qualidade";
        }
    }

    @Override
    public String getTipo() {
        return "RelatorioMalhaFerroviaria";
    }
}