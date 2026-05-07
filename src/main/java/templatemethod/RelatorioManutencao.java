package templatemethod;

public class RelatorioManutencao extends RelatorioDados {


    public String verificarAprovacao() {
        if (this.calcularQualidade() >= 90.0f) {
            return "Aprovado para Integracao";
        } else {
            return "Reprovado - Baixa Qualidade";
        }
    }
}