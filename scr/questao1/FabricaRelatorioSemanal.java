package questao1;

public class FabricaRelatorioSemanal extends FabricaDeRelatorios {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}