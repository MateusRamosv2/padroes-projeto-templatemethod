package templatemethod;

public abstract class RelatorioDados {

    private int idRelatorio;
    protected String analistaResponsavel;
    private float totalRegistros;
    private float registrosValidos;

    public int getIdRelatorio() {
        return idRelatorio;
    }

    public void setIdRelatorio(int idRelatorio) {
        this.idRelatorio = idRelatorio;
    }

    public String getAnalistaResponsavel() {
        return analistaResponsavel;
    }

    public void setAnalistaResponsavel(String analistaResponsavel) {
        this.analistaResponsavel = analistaResponsavel;
    }

    public float getTotalRegistros() {
        return totalRegistros;
    }

    public void setTotalRegistros(float totalRegistros) {
        this.totalRegistros = totalRegistros;
    }

    public float getRegistrosValidos() {
        return registrosValidos;
    }

    public void setRegistrosValidos(float registrosValidos) {
        this.registrosValidos = registrosValidos;
    }


    public float calcularQualidade() {
        if (totalRegistros == 0) return 0;
        return (this.registrosValidos / this.totalRegistros) * 100;
    }


    public abstract String verificarAprovacao();


    public String getTipo() {
        return "RelatorioGeral";
    }


    public String gerarSumario() {
        return getTipo() + "{" +
                "id=" + this.idRelatorio +
                ", analista='" + this.analistaResponsavel + '\'' +
                ", status=" + this.verificarAprovacao() +
                '}';
    }
}