package questao1;

public class FabricaRelatorioDiario extends FabricaDeRelatorios {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}