package questao2;

public class StrategyAgressiva implements CalculoRiscoStrategy {

    @Override
    public String calcular(String dadosCliente) {
        System.out.println("Calculando com ESTRATÉGIA AGRESSIVA para: " + dadosCliente);
        String perfil = "Perfil Agressivo (90% Ações, 10% Renda Fixa)";
        return perfil;
    }
}