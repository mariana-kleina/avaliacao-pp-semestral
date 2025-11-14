package questao1;

public class RelatorioSemanal implements Relatorio {

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Semanal:");
        System.out.println(" - Fonte de dados: Data Warehouse (DW)");
        System.out.println(" - Métricas: KPIs consolidados, Eficiência operacional");
        System.out.println(" - Formato: Dashboard Web Interativo");
        System.out.println("------------------------------------");
    }
}