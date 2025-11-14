package questao1;

public abstract class FabricaDeRelatorios {

    public abstract Relatorio criarRelatorio();

    public void processarRelatorio() {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerar();
    }
}