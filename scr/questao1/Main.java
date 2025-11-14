package questao1;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Iniciando sistema de logística...");
        
        FabricaDeRelatorios fabricaDiaria = new FabricaRelatorioDiario();
        fabricaDiaria.processarRelatorio();
        
        FabricaDeRelatorios fabricaSemanal = new FabricaRelatorioSemanal();
        fabricaSemanal.processarRelatorio();
    }
}