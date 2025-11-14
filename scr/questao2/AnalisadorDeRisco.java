package questao2;

public class AnalisadorDeRisco {

    private CalculoRiscoStrategy strategy;

    public AnalisadorDeRisco(CalculoRiscoStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(CalculoRiscoStrategy strategy) {
        this.strategy = strategy;
    }

    public void analisarPerfil(String dadosCliente) {
        System.out.println("\nIniciando análise de perfil...");
        String resultado = this.strategy.calcular(dadosCliente);
        System.out.println("Resultado da Análise: " + resultado);
    }
}