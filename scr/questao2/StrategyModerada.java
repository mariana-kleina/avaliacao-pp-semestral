package questao2;

public class StrategyModerada implements CalculoRiscoStrategy {

    @Override
    public String calcular(String dadosCliente) {
        System.out.println("Calculando com ESTRATÉGIA MODERADA para: " + dadosCliente);
        String perfil = "Perfil Moderado (50% Ações, 50% Renda Fixa)";
        return perfil;
    }
}