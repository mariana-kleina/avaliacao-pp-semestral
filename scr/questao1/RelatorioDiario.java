package questao1;

public class RelatorioDiario implements Relatorio {

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Diário:");
        System.out.println(" - Fonte de dados: Banco Operacional");
        System.out.println(" - Métricas: Entregas do dia, Status da frota");
        System.out.println(" - Formato: PDF Simples");
        System.out.println("------------------------------------");
    }
}